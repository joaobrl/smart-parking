package br.com.smart_parking.subscription.core.port.in.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record SubscriptionRequestDto(
        @NotNull(message = "O cliente é obrigatório.")
        @JsonProperty("cliente_id") UUID customerId,
        @NotNull(message = "O plano é obrigatório.")
        @JsonProperty("plano_id") UUID planId,
        @NotEmpty(message = "Informe ao menos uma placa.")
        @JsonProperty("placas") List<String> licensePlates
) {
}
