package br.com.smart_parking.parking.core.port.in.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record QuotaPolicyDto(
        @JsonProperty("percentual_idoso") Integer seniorPercentage,
        @JsonProperty("percentual_pcd") Integer disabledPercentage,
        @JsonProperty("percentual_eletrica") Integer electricPercentage,
        @JsonProperty("percentual_reserva_assinantes") Integer subscriberReservedPercentage
) {
}
