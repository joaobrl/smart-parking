package br.com.smart_parking.payment.core.port.in.dto;

import br.com.smart_parking.payment.core.domain.enums.PaymentMethod;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

public record PaymentConfirmationRequestDto(
        @NotNull(message = "A forma de pagamento é obrigatória.")
        @JsonProperty("forma_pagamento") PaymentMethod method
) {
}
