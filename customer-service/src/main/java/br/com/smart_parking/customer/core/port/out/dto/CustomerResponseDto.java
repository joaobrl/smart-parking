package br.com.smart_parking.customer.core.port.out.dto;

import br.com.smart_parking.customer.core.domain.enums.PreferentialType;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CustomerResponseDto(
        @JsonProperty("id") UUID id,
        @JsonProperty("nome") String name,
        @JsonProperty("cpf") String cpf,
        @JsonProperty("email") String email,
        @JsonProperty("telefone") String phone,
        @JsonProperty("data_nascimento") LocalDate birthDate,
        @JsonProperty("credencial_pcd") String disabilityCredential,
        @JsonProperty("preferencial") PreferentialType preferentialType,
        @JsonProperty("criado_em") LocalDateTime createdAt,
        @JsonProperty("atualizado_em") LocalDateTime updatedAt
) {
}
