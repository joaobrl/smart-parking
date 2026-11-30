package br.com.smart_parking.subscription.core.port.out.dto;

import br.com.smart_parking.subscription.core.domain.enums.SubscriptionStatus;
import br.com.smart_parking.subscription.core.domain.enums.VehicleCategory;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record SubscriptionVerificationResponseDto(
        @JsonProperty("assinatura_id") UUID subscriptionId,
        @JsonProperty("categoria") VehicleCategory category,
        @JsonProperty("eletrico") boolean electric,
        @JsonProperty("placas") List<String> licensePlates,
        @JsonProperty("status") SubscriptionStatus status,
        @JsonProperty("fim") LocalDate endDate
) {
}
