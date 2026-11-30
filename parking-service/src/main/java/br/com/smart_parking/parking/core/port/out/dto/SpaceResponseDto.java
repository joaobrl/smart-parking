package br.com.smart_parking.parking.core.port.out.dto;

import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.SpaceStatus;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SpaceResponseDto(
        @JsonProperty("id") UUID id,
        @JsonProperty("codigo") String code,
        @JsonProperty("estacionamento_id") UUID parkingId,
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrica") boolean electric,
        @JsonProperty("preferencial") PreferentialType preferentialType,
        @JsonProperty("status") SpaceStatus status,
        @JsonProperty("criado_em") LocalDateTime createdAt,
        @JsonProperty("atualizado_em") LocalDateTime updatedAt
) {
}
