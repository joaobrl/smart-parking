package br.com.smart_parking.access.infrastructure.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public record PriceCalculationResponse(
        @JsonProperty("valor") BigDecimal amount,
        @JsonProperty("regra_aplicada") String rule
) {
}
