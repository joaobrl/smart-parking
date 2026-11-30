package br.com.smart_parking.payment.api.kafka.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;
import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record TicketClosedEvent(
        UUID ticketId,
        String licensePlate,
        String paymentModel,
        BigDecimal amount
) {

    public boolean isChargeable() {
        return "AVULSO".equals(paymentModel) && amount != null && amount.signum() > 0;
    }
}
