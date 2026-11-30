package br.com.smart_parking.access.core.application.service;

import br.com.smart_parking.access.core.domain.AllocatedSpace;
import br.com.smart_parking.access.core.domain.LicensePlate;
import br.com.smart_parking.access.core.domain.PriceQuote;
import br.com.smart_parking.access.core.domain.SubscriptionInfo;
import br.com.smart_parking.access.core.domain.Ticket;
import br.com.smart_parking.access.core.domain.TicketFilter;
import br.com.smart_parking.access.core.domain.exception.BusinessException;
import br.com.smart_parking.access.core.domain.exception.NotFoundException;
import br.com.smart_parking.access.core.mapper.TicketWebMapper;
import br.com.smart_parking.access.core.port.in.TicketPortIn;
import br.com.smart_parking.access.core.port.in.dto.TicketRequestDto;
import br.com.smart_parking.access.core.port.out.ParkingClientPortOut;
import br.com.smart_parking.access.core.port.out.PricingClientPortOut;
import br.com.smart_parking.access.core.port.out.SubscriptionClientPortOut;
import br.com.smart_parking.access.core.port.out.TicketEventPortOut;
import br.com.smart_parking.access.core.port.out.TicketPortOut;
import br.com.smart_parking.access.core.port.out.dto.TicketResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TicketService implements TicketPortIn {

    private final TicketPortOut ticketPortOut;
    private final ParkingClientPortOut parkingClient;
    private final PricingClientPortOut pricingClient;
    private final SubscriptionClientPortOut subscriptionClient;
    private final TicketEventPortOut ticketEventPortOut;
    private final TicketWebMapper mapper;

    @Override
    public TicketResponseDto openTicket(TicketRequestDto request) {
        String plate = LicensePlate.normalize(request.licensePlate());
        if (ticketPortOut.existsOpenTicketForAnyPlate(List.of(plate))) {
            throw new BusinessException("Já existe um ticket aberto para o veículo com a placa " + plate + ".");
        }

        Optional<SubscriptionInfo> subscription = resolveSubscription(plate, request);
        boolean chargingAllowed = request.electric() && subscription.map(SubscriptionInfo::electric).orElse(true);

        AllocatedSpace space = parkingClient.allocateSpace(request.parkingId(), request.category(), chargingAllowed,
                request.preferentialType(), subscription.isPresent());

        Ticket ticket = Ticket.open(request.parkingId(), space, plate, request.category(), request.electric(),
                request.preferentialType(), subscription.map(SubscriptionInfo::subscriptionId).orElse(null));
        try {
            ticketPortOut.save(ticket);
        } catch (RuntimeException ex) {
            log.error("Falha ao salvar ticket da placa {}. Liberando a vaga {}.", plate, space.code());
            parkingClient.releaseSpace(space.id());
            throw ex;
        }

        ticketEventPortOut.publishTicketOpened(ticket);
        log.info("Ticket aberto: id={}, placa={}, estacionamento={}, vaga={}, modalidade={}",
                ticket.getId(), plate, ticket.getParkingId(), ticket.getSpaceCode(), ticket.getPaymentModel());
        return mapper.toResponse(ticket);
    }

    @Override
    public List<TicketResponseDto> listTickets(TicketFilter filter) {
        var normalizedFilter = filter.licensePlate() == null ? filter
                : new TicketFilter(filter.status(), filter.category(), filter.parkingId(), LicensePlate.normalize(filter.licensePlate()));
        return ticketPortOut.findAll(normalizedFilter).stream().map(mapper::toResponse).toList();
    }

    @Override
    public TicketResponseDto findTicket(UUID id) {
        return mapper.toResponse(getTicket(id));
    }

    @Override
    public TicketResponseDto closeTicket(UUID id) {
        Ticket ticket = getTicket(id);
        if (ticket.isClosed()) {
            throw new BusinessException("Ticket com id " + id + " já foi finalizado.");
        }

        LocalDateTime exitTime = LocalDateTime.now();
        PriceQuote quote = ticket.isSubscription()
                ? new PriceQuote(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP), Ticket.SUBSCRIPTION_RULE)
                : pricingClient.calculate(ticket.getCategory(), ticket.isElectricSpace(), ticket.getEntryTime(), exitTime);

        ticket.close(exitTime, quote);
        ticketPortOut.save(ticket);
        ticketEventPortOut.publishTicketClosed(ticket);
        log.info("Ticket finalizado: id={}, placa={}, valor={}, regra={}",
                ticket.getId(), ticket.getLicensePlate(), ticket.getPrice(), ticket.getPricingRule());
        return mapper.toResponse(ticket);
    }

    private Optional<SubscriptionInfo> resolveSubscription(String plate, TicketRequestDto request) {
        Optional<SubscriptionInfo> found = subscriptionClient.findActiveSubscription(plate);
        if (found.isEmpty()) {
            return Optional.empty();
        }
        SubscriptionInfo subscription = found.get();
        if (!subscription.covers(request.category())) {
            log.warn("Assinatura {} não cobre a categoria {}. Entrada da placa {} será avulsa.",
                    subscription.subscriptionId(), request.category().getLabel(), plate);
            return Optional.empty();
        }
        List<String> otherPlates = subscription.otherPlates(plate);
        if (!otherPlates.isEmpty() && ticketPortOut.existsOpenTicketForAnyPlate(otherPlates)) {
            throw new BusinessException("Já existe outro veículo desta assinatura dentro da rede. "
                    + "Apenas um veículo por assinatura pode estar estacionado por vez.");
        }
        return found;
    }

    private Ticket getTicket(UUID id) {
        return ticketPortOut.findById(id)
                .orElseThrow(() -> new NotFoundException("Ticket com id " + id + " não encontrado."));
    }
}
