package br.com.smart_parking.access.core.domain;

import br.com.smart_parking.access.core.domain.enums.TicketStatus;
import br.com.smart_parking.access.core.domain.enums.VehicleCategory;

import java.util.UUID;

public record TicketFilter(
        TicketStatus status,
        VehicleCategory category,
        UUID parkingId,
        String licensePlate
) {
}
