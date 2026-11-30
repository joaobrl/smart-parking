package br.com.smart_parking.parking.core.port.out.dto;

import br.com.smart_parking.parking.core.port.in.dto.AddressDto;
import br.com.smart_parking.parking.core.port.in.dto.QuotaPolicyDto;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ParkingResponseDto(
        @JsonProperty("id") UUID id,
        @JsonProperty("nome") String name,
        @JsonProperty("endereco") AddressDto address,
        @JsonProperty("cotas") QuotaPolicyDto quotaPolicy,
        @JsonProperty("criado_em") LocalDateTime createdAt,
        @JsonProperty("atualizado_em") LocalDateTime updatedAt
) {
}
