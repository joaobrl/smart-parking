package br.com.smart_parking.access.infrastructure.messaging.event;

import java.time.LocalDateTime;
import java.util.UUID;

public record TicketOpenedEvent(
        UUID ticketId,
        UUID parkingId,
        UUID spaceId,
        String spaceCode,
        String licensePlate,
        String vehicleCategory,
        String paymentModel,
        UUID subscriptionId,
        LocalDateTime entryTime
) {
}
