package br.com.smart_parking.access.infrastructure.client.dto;

import br.com.smart_parking.access.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public record PriceCalculationRequest(
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrico") boolean electric,
        @JsonProperty("entrada") LocalDateTime entryTime,
        @JsonProperty("saida") LocalDateTime exitTime
) {
}
