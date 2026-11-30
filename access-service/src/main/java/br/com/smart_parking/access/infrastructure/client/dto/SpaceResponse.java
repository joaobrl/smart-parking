package br.com.smart_parking.access.infrastructure.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SpaceResponse(
        @JsonProperty("id") UUID id,
        @JsonProperty("codigo") String code,
        @JsonProperty("eletrica") boolean electric
) {
}
