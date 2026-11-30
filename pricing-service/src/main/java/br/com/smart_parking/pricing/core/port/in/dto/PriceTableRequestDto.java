package br.com.smart_parking.pricing.core.port.in.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalTime;

public record PriceTableRequestDto(
        @NotNull(message = "O valor da fração é obrigatório.")
        @Positive(message = "O valor da fração deve ser maior que zero.")
        @JsonProperty("valor_fracao") BigDecimal fractionPrice,
        @NotNull(message = "A duração da fração é obrigatória.")
        @Positive(message = "A duração da fração deve ser maior que zero.")
        @JsonProperty("minutos_fracao") Integer fractionMinutes,
        @NotNull(message = "A tolerância é obrigatória.")
        @PositiveOrZero(message = "A tolerância não pode ser negativa.")
        @JsonProperty("tolerancia_minutos") Integer toleranceMinutes,
        @NotNull(message = "O teto da diária é obrigatório.")
        @JsonProperty("teto_diaria") BigDecimal dailyCap,
        @NotNull(message = "O valor do pernoite é obrigatório.")
        @JsonProperty("valor_pernoite") BigDecimal overnightPrice,
        @NotNull(message = "O início do pernoite é obrigatório.")
        @JsonProperty("inicio_pernoite") LocalTime overnightStart,
        @NotNull(message = "O fim do pernoite é obrigatório.")
        @JsonProperty("fim_pernoite") LocalTime overnightEnd
) {
}
