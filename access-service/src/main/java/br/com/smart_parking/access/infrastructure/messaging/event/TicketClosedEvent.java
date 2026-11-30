package br.com.smart_parking.access.infrastructure.messaging.event;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TicketClosedEvent(
        UUID ticketId,
        UUID parkingId,
        UUID spaceId,
        String licensePlate,
        String vehicleCategory,
        String paymentModel,
        UUID subscriptionId,
        LocalDateTime entryTime,
        LocalDateTime exitTime,
        BigDecimal amount,
        String pricingRule
) {
}
