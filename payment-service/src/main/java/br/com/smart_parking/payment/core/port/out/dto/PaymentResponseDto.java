package br.com.smart_parking.payment.core.port.out.dto;

import br.com.smart_parking.payment.core.domain.enums.PaymentMethod;
import br.com.smart_parking.payment.core.domain.enums.PaymentReferenceType;
import br.com.smart_parking.payment.core.domain.enums.PaymentStatus;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentResponseDto(
        @JsonProperty("id") UUID id,
        @JsonProperty("tipo") PaymentReferenceType referenceType,
        @JsonProperty("referencia_id") UUID referenceId,
        @JsonProperty("cliente_id") UUID customerId,
        @JsonProperty("descricao") String description,
        @JsonProperty("valor") BigDecimal amount,
        @JsonProperty("status") PaymentStatus status,
        @JsonProperty("forma_pagamento") PaymentMethod method,
        @JsonProperty("criado_em") LocalDateTime createdAt,
        @JsonProperty("pago_em") LocalDateTime paidAt,
        @JsonProperty("cancelado_em") LocalDateTime canceledAt
) {
}
