package br.com.smart_parking.pricing.core.port.in.dto;

import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record PriceCalculationRequestDto(
        @NotNull(message = "A categoria do veículo é obrigatória.")
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrico") boolean electric,
        @NotNull(message = "A data de entrada é obrigatória.")
        @JsonProperty("entrada") LocalDateTime entryTime,
        @NotNull(message = "A data de saída é obrigatória.")
        @JsonProperty("saida") LocalDateTime exitTime
) {
}
