package br.com.smart_parking.pricing.core.port.out.dto;

import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

public record PriceTableResponseDto(
        @JsonProperty("id") UUID id,
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrico") boolean electric,
        @JsonProperty("valor_fracao") BigDecimal fractionPrice,
        @JsonProperty("minutos_fracao") int fractionMinutes,
        @JsonProperty("tolerancia_minutos") int toleranceMinutes,
        @JsonProperty("teto_diaria") BigDecimal dailyCap,
        @JsonProperty("valor_pernoite") BigDecimal overnightPrice,
        @JsonProperty("inicio_pernoite") LocalTime overnightStart,
        @JsonProperty("fim_pernoite") LocalTime overnightEnd,
        @JsonProperty("atualizado_em") LocalDateTime updatedAt
) {
}
