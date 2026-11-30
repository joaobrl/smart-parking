package br.com.smart_parking.parking.core.port.in.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ParkingRequestDto(
        @NotBlank(message = "O nome do estacionamento é obrigatório.")
        @JsonProperty("nome") String name,
        @Valid
        @NotNull(message = "O endereço é obrigatório.")
        @JsonProperty("endereco") AddressDto address,
        @JsonProperty("cotas") QuotaPolicyDto quotaPolicy
) {
}
