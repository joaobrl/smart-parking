package br.com.smart_parking.subscription.core.port.out.dto;

import br.com.smart_parking.subscription.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record PlanResponseDto(
        @JsonProperty("id") UUID id,
        @JsonProperty("nome") String name,
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrico") boolean electric,
        @JsonProperty("valor_mensal") BigDecimal monthlyPrice,
        @JsonProperty("ativo") boolean active,
        @JsonProperty("criado_em") LocalDateTime createdAt
) {
}
