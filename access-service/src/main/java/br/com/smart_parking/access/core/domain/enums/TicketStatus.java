package br.com.smart_parking.access.core.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.stream.Collectors;

@Getter
@RequiredArgsConstructor
public enum TicketStatus {

    OPEN("ABERTO"),
    CLOSED("FECHADO");

    @JsonValue
    private final String label;

    @JsonCreator
    public static TicketStatus fromLabel(String value) {
        return Arrays.stream(values())
                .filter(status -> status.label.equalsIgnoreCase(value) || status.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Status de ticket inválido: " + value
                        + ". Valores aceitos: " + Arrays.stream(values()).map(TicketStatus::getLabel).collect(Collectors.joining(", "))));
    }
}
