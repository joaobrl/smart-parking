package br.com.smart_parking.pricing.core.port.out.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public record PriceCalculationResponseDto(
        @JsonProperty("valor") BigDecimal amount,
        @JsonProperty("regra_aplicada") String strategy,
        @JsonProperty("minutos_permanencia") long durationInMinutes
) {
}
