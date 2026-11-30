package br.com.smart_parking.access.infrastructure.client.dto;

import br.com.smart_parking.access.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SubscriptionVerificationResponse(
        @JsonProperty("assinatura_id") UUID subscriptionId,
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrico") boolean electric,
        @JsonProperty("placas") List<String> licensePlates
) {
}
