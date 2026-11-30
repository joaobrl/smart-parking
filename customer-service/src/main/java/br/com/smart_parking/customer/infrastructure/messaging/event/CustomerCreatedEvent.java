package br.com.smart_parking.customer.infrastructure.messaging.event;

import java.util.UUID;

public record CustomerCreatedEvent(
        UUID customerId,
        String name,
        String email,
        String phone
) {
}
