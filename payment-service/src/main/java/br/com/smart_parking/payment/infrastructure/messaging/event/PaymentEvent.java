package br.com.smart_parking.payment.infrastructure.messaging.event;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record PaymentEvent(
        UUID paymentId,
        String referenceType,
        UUID referenceId,
        UUID customerId,
        String description,
        BigDecimal amount,
        String status,
        String method,
        LocalDateTime paidAt
) {
}
