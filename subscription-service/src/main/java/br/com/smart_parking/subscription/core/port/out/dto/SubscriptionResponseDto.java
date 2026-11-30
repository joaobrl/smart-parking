package br.com.smart_parking.subscription.core.port.out.dto;

import br.com.smart_parking.subscription.core.domain.enums.SubscriptionStatus;
import br.com.smart_parking.subscription.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SubscriptionResponseDto(
        @JsonProperty("id") UUID id,
        @JsonProperty("cliente_id") UUID customerId,
        @JsonProperty("plano_id") UUID planId,
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrico") boolean electric,
        @JsonProperty("valor_mensal") BigDecimal monthlyPrice,
        @JsonProperty("placas") List<String> licensePlates,
        @JsonProperty("status") SubscriptionStatus status,
        @JsonProperty("inicio") LocalDate startDate,
        @JsonProperty("fim") LocalDate endDate,
        @JsonProperty("criado_em") LocalDateTime createdAt,
        @JsonProperty("cancelado_em") LocalDateTime canceledAt
) {
}
