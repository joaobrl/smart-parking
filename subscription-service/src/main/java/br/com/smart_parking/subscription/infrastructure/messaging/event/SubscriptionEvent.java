package br.com.smart_parking.subscription.infrastructure.messaging.event;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record SubscriptionEvent(
        UUID subscriptionId,
        UUID customerId,
        UUID planId,
        String vehicleCategory,
        boolean electric,
        BigDecimal monthlyPrice,
        List<String> licensePlates,
        String status,
        LocalDate startDate,
        LocalDate endDate
) {
}
