package br.com.smart_parking.subscription.core.application.service;

import br.com.smart_parking.subscription.core.domain.LicensePlate;
import br.com.smart_parking.subscription.core.domain.Plan;
import br.com.smart_parking.subscription.core.domain.Subscription;
import br.com.smart_parking.subscription.core.domain.enums.SubscriptionStatus;
import br.com.smart_parking.subscription.core.domain.exception.BusinessException;
import br.com.smart_parking.subscription.core.domain.exception.NotFoundException;
import br.com.smart_parking.subscription.core.mapper.SubscriptionWebMapper;
import br.com.smart_parking.subscription.core.port.in.SubscriptionPortIn;
import br.com.smart_parking.subscription.core.port.in.dto.SubscriptionRequestDto;
import br.com.smart_parking.subscription.core.port.out.CustomerClientPortOut;
import br.com.smart_parking.subscription.core.port.out.PlanPortOut;
import br.com.smart_parking.subscription.core.port.out.SubscriptionEventPortOut;
import br.com.smart_parking.subscription.core.port.out.SubscriptionPortOut;
import br.com.smart_parking.subscription.core.port.out.dto.SubscriptionResponseDto;
import br.com.smart_parking.subscription.core.port.out.dto.SubscriptionVerificationResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class SubscriptionService implements SubscriptionPortIn {

    private static final Set<SubscriptionStatus> BLOCKING_STATUSES = Set.of(SubscriptionStatus.ACTIVE, SubscriptionStatus.SUSPENDED);

    private final SubscriptionPortOut subscriptionPortOut;
    private final PlanPortOut planPortOut;
    private final CustomerClientPortOut customerClient;
    private final SubscriptionEventPortOut subscriptionEventPortOut;
    private final SubscriptionWebMapper mapper;

    @Override
    public SubscriptionResponseDto createSubscription(SubscriptionRequestDto request) {
        Plan plan = planPortOut.findById(request.planId())
                .orElseThrow(() -> new NotFoundException("Plano com id " + request.planId() + " não encontrado."));
        if (!customerClient.customerExists(request.customerId())) {
            throw new NotFoundException("Cliente com id " + request.customerId() + " não encontrado.");
        }

        var subscription = Subscription.create(request.customerId(), plan, request.licensePlates(), LocalDate.now());
        for (String plate : subscription.getLicensePlates()) {
            if (subscriptionPortOut.existsByLicensePlateAndStatusIn(plate, BLOCKING_STATUSES)) {
                throw new BusinessException("A placa " + plate + " já está vinculada a outra assinatura ativa ou suspensa.");
            }
        }

        subscriptionPortOut.save(subscription);
        subscriptionEventPortOut.publishSubscriptionCreated(subscription);
        log.info("Assinatura criada: id={}, cliente={}, plano={}, placas={}",
                subscription.getId(), subscription.getCustomerId(), plan.getName(), subscription.getLicensePlates());
        return mapper.toResponse(subscription);
    }

    @Override
    public List<SubscriptionResponseDto> listSubscriptions(UUID customerId, SubscriptionStatus status) {
        return subscriptionPortOut.findAll(customerId, status).stream().map(mapper::toResponse).toList();
    }

    @Override
    public SubscriptionResponseDto findSubscription(UUID id) {
        return mapper.toResponse(getSubscription(id));
    }

    @Override
    public SubscriptionResponseDto cancelSubscription(UUID id) {
        var subscription = getSubscription(id);
        subscription.cancel();
        subscriptionPortOut.save(subscription);
        subscriptionEventPortOut.publishSubscriptionCanceled(subscription);
        log.info("Assinatura cancelada: id={}", id);
        return mapper.toResponse(subscription);
    }

    @Override
    public SubscriptionVerificationResponseDto verifyLicensePlate(String licensePlate) {
        String plate = LicensePlate.normalize(licensePlate);
        return subscriptionPortOut.findByLicensePlateAndStatus(plate, SubscriptionStatus.ACTIVE)
                .map(mapper::toVerification)
                .orElseThrow(() -> new NotFoundException("Nenhuma assinatura ativa encontrada para a placa " + plate + "."));
    }

    @Override
    public void expireDueSubscriptions() {
        LocalDate today = LocalDate.now();
        int expired = 0;
        for (Subscription subscription : subscriptionPortOut.findActiveEndingBefore(today)) {
            if (subscription.expireIfDue(today)) {
                subscriptionPortOut.save(subscription);
                expired++;
            }
        }
        log.info("Rotina de expiração concluída: {} assinatura(s) expirada(s).", expired);
    }

    private Subscription getSubscription(UUID id) {
        return subscriptionPortOut.findById(id)
                .orElseThrow(() -> new NotFoundException("Assinatura com id " + id + " não encontrada."));
    }
}
