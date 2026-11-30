package br.com.smart_parking.parking.core.port.out.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.UUID;

public record QuotaComplianceResponseDto(
        @JsonProperty("estacionamento_id") UUID parkingId,
        @JsonProperty("total_vagas") int totalSpaces,
        @JsonProperty("conforme") boolean compliant,
        @JsonProperty("itens") List<ItemDto> items
) {

    public record ItemDto(
            @JsonProperty("tipo") String type,
            @JsonProperty("exigido") int required,
            @JsonProperty("atual") int current,
            @JsonProperty("conforme") boolean compliant
    ) {
    }
}
