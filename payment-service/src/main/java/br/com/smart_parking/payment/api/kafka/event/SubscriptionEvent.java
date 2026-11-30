package br.com.smart_parking.payment.api.kafka.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;
import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SubscriptionEvent(
        UUID subscriptionId,
        UUID customerId,
        BigDecimal monthlyPrice
) {
}
