package br.com.smart_parking.access.core.application.service;

import br.com.smart_parking.access.core.domain.AllocatedSpace;
import br.com.smart_parking.access.core.domain.PriceQuote;
import br.com.smart_parking.access.core.domain.SubscriptionInfo;
import br.com.smart_parking.access.core.domain.Ticket;
import br.com.smart_parking.access.core.domain.enums.PaymentModel;
import br.com.smart_parking.access.core.domain.enums.TicketStatus;
import br.com.smart_parking.access.core.domain.enums.VehicleCategory;
import br.com.smart_parking.access.core.domain.exception.BusinessException;
import br.com.smart_parking.access.core.domain.exception.NotFoundException;
import br.com.smart_parking.access.core.mapper.TicketWebMapper;
import br.com.smart_parking.access.core.port.in.dto.TicketRequestDto;
import br.com.smart_parking.access.core.port.out.ParkingClientPortOut;
import br.com.smart_parking.access.core.port.out.PricingClientPortOut;
import br.com.smart_parking.access.core.port.out.SubscriptionClientPortOut;
import br.com.smart_parking.access.core.port.out.TicketEventPortOut;
import br.com.smart_parking.access.core.port.out.TicketPortOut;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.BDDMockito.willThrow;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class TicketServiceTest {

    private static final UUID PARKING_ID = UUID.randomUUID();
    private static final AllocatedSpace SPACE = new AllocatedSpace(UUID.randomUUID(), "A1", false);

    @Mock
    private TicketPortOut ticketPortOut;
    @Mock
    private ParkingClientPortOut parkingClient;
    @Mock
    private PricingClientPortOut pricingClient;
    @Mock
    private SubscriptionClientPortOut subscriptionClient;
    @Mock
    private TicketEventPortOut ticketEventPortOut;
    @Mock
    private TicketWebMapper mapper;

    @InjectMocks
    private TicketService service;

    private TicketRequestDto request(String plate, VehicleCategory category, boolean electric) {
        return new TicketRequestDto(PARKING_ID, plate, category, electric, null);
    }

    @Test
    void shouldOpenPayPerUseTicketWhenPlateHasNoSubscription() {
        given(ticketPortOut.existsOpenTicketForAnyPlate(List.of("ABC1D23"))).willReturn(false);
        given(subscriptionClient.findActiveSubscription("ABC1D23")).willReturn(Optional.empty());
        given(parkingClient.allocateSpace(PARKING_ID, VehicleCategory.CAR, false, null, false)).willReturn(SPACE);

        service.openTicket(request("abc-1d23", VehicleCategory.CAR, false));

        var captor = ArgumentCaptor.forClass(Ticket.class);
        then(ticketPortOut).should().save(captor.capture());
        Ticket ticket = captor.getValue();
        assertEquals("ABC1D23", ticket.getLicensePlate());
        assertEquals(PaymentModel.PAY_PER_USE, ticket.getPaymentModel());
        assertEquals(TicketStatus.OPEN, ticket.getStatus());
        assertEquals(SPACE.id(), ticket.getSpaceId());
        assertNull(ticket.getSubscriptionId());
        then(ticketEventPortOut).should().publishTicketOpened(ticket);
    }

    @Test
    void shouldRejectInvalidPlate() {
        var exception = assertThrows(BusinessException.class, () -> service.openTicket(request("12345", VehicleCategory.CAR, false)));

        assertEquals("Placa inválida: 12345. Use o formato ABC1234 ou ABC1D23.", exception.getMessage());
        then(parkingClient).shouldHaveNoInteractions();
    }

    @Test
    void shouldRejectWhenPlateAlreadyHasOpenTicket() {
        given(ticketPortOut.existsOpenTicketForAnyPlate(List.of("ABC1234"))).willReturn(true);

        var exception = assertThrows(BusinessException.class, () -> service.openTicket(request("ABC1234", VehicleCategory.CAR, false)));

        assertEquals("Já existe um ticket aberto para o veículo com a placa ABC1234.", exception.getMessage());
        then(parkingClient).shouldHaveNoInteractions();
    }

    @Test
    void shouldOpenSubscriptionTicketWhenPlanCoversCategory() {
        UUID subscriptionId = UUID.randomUUID();
        given(ticketPortOut.existsOpenTicketForAnyPlate(List.of("ABC1234"))).willReturn(false);
        given(subscriptionClient.findActiveSubscription("ABC1234")).willReturn(Optional.of(
                new SubscriptionInfo(subscriptionId, VehicleCategory.CAR, false, List.of("ABC1234"))));
        given(parkingClient.allocateSpace(PARKING_ID, VehicleCategory.CAR, false, null, true)).willReturn(SPACE);

        service.openTicket(request("ABC1234", VehicleCategory.CAR, false));

        var captor = ArgumentCaptor.forClass(Ticket.class);
        then(ticketPortOut).should().save(captor.capture());
        assertEquals(PaymentModel.SUBSCRIPTION, captor.getValue().getPaymentModel());
        assertEquals(subscriptionId, captor.getValue().getSubscriptionId());
    }

    @Test
    void shouldTreatAsPayPerUseWhenPlanDoesNotCoverCategory() {
        given(ticketPortOut.existsOpenTicketForAnyPlate(List.of("ABC1234"))).willReturn(false);
        given(subscriptionClient.findActiveSubscription("ABC1234")).willReturn(Optional.of(
                new SubscriptionInfo(UUID.randomUUID(), VehicleCategory.MOTORCYCLE, false, List.of("ABC1234"))));
        given(parkingClient.allocateSpace(PARKING_ID, VehicleCategory.CAR, false, null, false)).willReturn(SPACE);

        service.openTicket(request("ABC1234", VehicleCategory.CAR, false));

        var captor = ArgumentCaptor.forClass(Ticket.class);
        then(ticketPortOut).should().save(captor.capture());
        assertEquals(PaymentModel.PAY_PER_USE, captor.getValue().getPaymentModel());
    }

    @Test
    void shouldNotAllowChargingSpaceWhenElectricVehicleHasRegularPlan() {
        given(ticketPortOut.existsOpenTicketForAnyPlate(List.of("ABC1234"))).willReturn(false);
        given(subscriptionClient.findActiveSubscription("ABC1234")).willReturn(Optional.of(
                new SubscriptionInfo(UUID.randomUUID(), VehicleCategory.CAR, false, List.of("ABC1234"))));
        given(parkingClient.allocateSpace(PARKING_ID, VehicleCategory.CAR, false, null, true)).willReturn(SPACE);

        service.openTicket(request("ABC1234", VehicleCategory.CAR, true));

        then(parkingClient).should().allocateSpace(PARKING_ID, VehicleCategory.CAR, false, null, true);
    }

    @Test
    void shouldRejectWhenAnotherVehicleOfSubscriptionIsInside() {
        given(ticketPortOut.existsOpenTicketForAnyPlate(List.of("ABC1234"))).willReturn(false);
        given(subscriptionClient.findActiveSubscription("ABC1234")).willReturn(Optional.of(
                new SubscriptionInfo(UUID.randomUUID(), VehicleCategory.CAR, false, List.of("ABC1234", "XYZ9876"))));
        given(ticketPortOut.existsOpenTicketForAnyPlate(List.of("XYZ9876"))).willReturn(true);

        assertThrows(BusinessException.class, () -> service.openTicket(request("ABC1234", VehicleCategory.CAR, false)));
        then(parkingClient).shouldHaveNoInteractions();
    }

    @Test
    void shouldReleaseSpaceWhenTicketCannotBeSaved() {
        given(ticketPortOut.existsOpenTicketForAnyPlate(List.of("ABC1234"))).willReturn(false);
        given(subscriptionClient.findActiveSubscription("ABC1234")).willReturn(Optional.empty());
        given(parkingClient.allocateSpace(PARKING_ID, VehicleCategory.CAR, false, null, false)).willReturn(SPACE);
        var failure = new IllegalStateException("repository unavailable");
        willThrow(failure).given(ticketPortOut).save(any());

        var exception = assertThrows(IllegalStateException.class, () -> service.openTicket(request("ABC1234", VehicleCategory.CAR, false)));

        assertSame(failure, exception);
        then(parkingClient).should().releaseSpace(SPACE.id());
        then(ticketEventPortOut).shouldHaveNoInteractions();
    }

    @Test
    void shouldClosePayPerUseTicketWithCalculatedPrice() {
        Ticket ticket = Ticket.open(PARKING_ID, SPACE, "ABC1234", VehicleCategory.CAR, false, null, null);
        given(ticketPortOut.findById(ticket.getId())).willReturn(Optional.of(ticket));
        given(pricingClient.calculate(any(), anyBoolean(), any(), any())).willReturn(new PriceQuote(new BigDecimal("16.00"), "FRACAO"));

        service.closeTicket(ticket.getId());

        assertEquals(TicketStatus.CLOSED, ticket.getStatus());
        assertEquals(new BigDecimal("16.00"), ticket.getPrice());
        assertEquals("FRACAO", ticket.getPricingRule());
        then(ticketPortOut).should().save(ticket);
        then(ticketEventPortOut).should().publishTicketClosed(ticket);
    }

    @Test
    void shouldCloseSubscriptionTicketWithoutCharging() {
        Ticket ticket = Ticket.open(PARKING_ID, SPACE, "ABC1234", VehicleCategory.CAR, false, null, UUID.randomUUID());
        given(ticketPortOut.findById(ticket.getId())).willReturn(Optional.of(ticket));

        service.closeTicket(ticket.getId());

        assertEquals(new BigDecimal("0.00"), ticket.getPrice());
        assertEquals(Ticket.SUBSCRIPTION_RULE, ticket.getPricingRule());
        then(pricingClient).shouldHaveNoInteractions();
    }

    @Test
    void shouldRejectClosingAlreadyClosedTicket() {
        Ticket ticket = Ticket.open(PARKING_ID, SPACE, "ABC1234", VehicleCategory.CAR, false, null, UUID.randomUUID());
        ticket.close(ticket.getEntryTime().plusHours(1), new PriceQuote(BigDecimal.ZERO, "ASSINATURA"));
        given(ticketPortOut.findById(ticket.getId())).willReturn(Optional.of(ticket));

        var exception = assertThrows(BusinessException.class, () -> service.closeTicket(ticket.getId()));

        assertEquals("Ticket com id " + ticket.getId() + " já foi finalizado.", exception.getMessage());
        then(ticketPortOut).should(never()).save(any());
    }

    @Test
    void shouldPropagatePricingFailureWithoutSaving() {
        Ticket ticket = Ticket.open(PARKING_ID, SPACE, "ABC1234", VehicleCategory.CAR, false, null, null);
        given(ticketPortOut.findById(ticket.getId())).willReturn(Optional.of(ticket));
        var failure = new IllegalStateException("pricing unavailable");
        given(pricingClient.calculate(any(), anyBoolean(), any(), any())).willThrow(failure);

        var exception = assertThrows(IllegalStateException.class, () -> service.closeTicket(ticket.getId()));

        assertSame(failure, exception);
        assertEquals(TicketStatus.OPEN, ticket.getStatus());
        then(ticketPortOut).should(never()).save(any());
    }

    @Test
    void shouldFailWhenTicketDoesNotExist() {
        UUID id = UUID.randomUUID();
        given(ticketPortOut.findById(id)).willReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.findTicket(id));
    }
}
