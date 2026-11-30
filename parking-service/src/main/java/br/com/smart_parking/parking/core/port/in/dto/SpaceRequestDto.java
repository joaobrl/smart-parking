package br.com.smart_parking.parking.core.port.in.dto;

import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SpaceRequestDto(
        @NotBlank(message = "O código da vaga é obrigatório.")
        @JsonProperty("codigo") String code,
        @NotNull(message = "A categoria da vaga é obrigatória.")
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrica") boolean electric,
        @JsonProperty("preferencial") PreferentialType preferentialType
) {
}
