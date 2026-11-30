package br.com.smart_parking.subscription.api.scheduler;

import br.com.smart_parking.subscription.core.port.in.SubscriptionPortIn;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SubscriptionExpirationScheduler {

    private final SubscriptionPortIn subscriptionPortIn;

    @Scheduled(cron = "${smart-parking.scheduler.subscription-expiration-cron}")
    public void expireDueSubscriptions() {
        log.info("Iniciando rotina de expiração de assinaturas.");
        subscriptionPortIn.expireDueSubscriptions();
    }
}
