package br.com.smart_parking.subscription.core.port.in.dto;

import br.com.smart_parking.subscription.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PlanRequestDto(
        @NotBlank(message = "O nome do plano é obrigatório.")
        @JsonProperty("nome") String name,
        @NotNull(message = "A categoria do veículo é obrigatória.")
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrico") boolean electric,
        @NotNull(message = "O valor mensal é obrigatório.")
        @Positive(message = "O valor mensal deve ser maior que zero.")
        @JsonProperty("valor_mensal") BigDecimal monthlyPrice
) {
}
