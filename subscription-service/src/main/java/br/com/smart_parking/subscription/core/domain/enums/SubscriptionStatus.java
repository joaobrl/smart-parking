package br.com.smart_parking.subscription.core.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.stream.Collectors;

@Getter
@RequiredArgsConstructor
public enum SubscriptionStatus {

    ACTIVE("ATIVA"),
    SUSPENDED("SUSPENSA"),
    CANCELED("CANCELADA"),
    EXPIRED("EXPIRADA");

    @JsonValue
    private final String label;

    @JsonCreator
    public static SubscriptionStatus fromLabel(String value) {
        return Arrays.stream(values())
                .filter(status -> status.label.equalsIgnoreCase(value) || status.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Status de assinatura inválido: " + value
                        + ". Valores aceitos: " + Arrays.stream(values()).map(SubscriptionStatus::getLabel).collect(Collectors.joining(", "))));
    }
}
