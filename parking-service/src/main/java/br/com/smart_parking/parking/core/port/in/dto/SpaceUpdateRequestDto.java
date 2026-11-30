package br.com.smart_parking.parking.core.port.in.dto;

import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonProperty;

public record SpaceUpdateRequestDto(
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrica") Boolean electric,
        @JsonProperty("preferencial") PreferentialType preferentialType
) {
}
