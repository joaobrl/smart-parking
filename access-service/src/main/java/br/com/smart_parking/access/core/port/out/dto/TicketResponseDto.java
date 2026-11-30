package br.com.smart_parking.access.core.port.out.dto;

import br.com.smart_parking.access.core.domain.enums.PaymentModel;
import br.com.smart_parking.access.core.domain.enums.PreferentialType;
import br.com.smart_parking.access.core.domain.enums.TicketStatus;
import br.com.smart_parking.access.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record TicketResponseDto(
        @JsonProperty("id") UUID id,
        @JsonProperty("estacionamento_id") UUID parkingId,
        @JsonProperty("vaga_id") UUID spaceId,
        @JsonProperty("vaga_codigo") String spaceCode,
        @JsonProperty("vaga_com_recarga") boolean electricSpace,
        @JsonProperty("placa") String licensePlate,
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrico") boolean electric,
        @JsonProperty("preferencial") PreferentialType preferentialType,
        @JsonProperty("status") TicketStatus status,
        @JsonProperty("modalidade_pagamento") PaymentModel paymentModel,
        @JsonProperty("assinatura_id") UUID subscriptionId,
        @JsonProperty("entrada") LocalDateTime entryTime,
        @JsonProperty("saida") LocalDateTime exitTime,
        @JsonProperty("valor") BigDecimal price,
        @JsonProperty("regra_tarifa") String pricingRule
) {
}
