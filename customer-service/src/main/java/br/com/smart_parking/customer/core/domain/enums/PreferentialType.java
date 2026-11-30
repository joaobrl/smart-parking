package br.com.smart_parking.customer.core.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.stream.Collectors;

@Getter
@RequiredArgsConstructor
public enum PreferentialType {

    NONE("NENHUMA"),
    SENIOR("IDOSO"),
    DISABLED("PCD");

    @JsonValue
    private final String label;

    @JsonCreator
    public static PreferentialType fromLabel(String value) {
        return Arrays.stream(values())
                .filter(type -> type.label.equalsIgnoreCase(value) || type.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Tipo de vaga preferencial inválido: " + value
                        + ". Valores aceitos: " + Arrays.stream(values()).map(PreferentialType::getLabel).collect(Collectors.joining(", "))));
    }
}
