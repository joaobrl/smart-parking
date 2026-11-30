package br.com.smart_parking.parking.core.port.in.dto;

import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record SpaceAllocationRequestDto(
        @NotNull(message = "O estacionamento é obrigatório.")
        @JsonProperty("estacionamento_id") UUID parkingId,
        @NotNull(message = "A categoria do veículo é obrigatória.")
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrico") boolean electric,
        @JsonProperty("preferencial") PreferentialType preferentialType,
        @JsonProperty("assinante") boolean subscriber
) {
}
