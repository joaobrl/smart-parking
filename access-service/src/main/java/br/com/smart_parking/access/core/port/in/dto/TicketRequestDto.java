package br.com.smart_parking.access.core.port.in.dto;

import br.com.smart_parking.access.core.domain.enums.PreferentialType;
import br.com.smart_parking.access.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record TicketRequestDto(
        @NotNull(message = "O estacionamento é obrigatório.")
        @JsonProperty("estacionamento_id") UUID parkingId,
        @NotBlank(message = "A placa do veículo é obrigatória.")
        @JsonProperty("placa") String licensePlate,
        @NotNull(message = "A categoria do veículo é obrigatória.")
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrico") boolean electric,
        @JsonProperty("preferencial") PreferentialType preferentialType
) {
}
