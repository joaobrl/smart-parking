package br.com.smart_parking.access.infrastructure.client.dto;

import br.com.smart_parking.access.core.domain.enums.PreferentialType;
import br.com.smart_parking.access.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record SpaceAllocationRequest(
        @JsonProperty("estacionamento_id") UUID parkingId,
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrico") boolean electric,
        @JsonProperty("preferencial") PreferentialType preferentialType,
        @JsonProperty("assinante") boolean subscriber
) {
}
