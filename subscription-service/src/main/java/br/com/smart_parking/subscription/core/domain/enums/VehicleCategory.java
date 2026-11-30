package br.com.smart_parking.subscription.core.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.stream.Collectors;

@Getter
@RequiredArgsConstructor
public enum VehicleCategory {

    CAR("CARRO"),
    MOTORCYCLE("MOTO"),
    TRUCK("CAMINHAO");

    @JsonValue
    private final String label;

    @JsonCreator
    public static VehicleCategory fromLabel(String value) {
        return Arrays.stream(values())
                .filter(category -> category.label.equalsIgnoreCase(value) || category.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Categoria de veículo inválida: " + value
                        + ". Valores aceitos: " + Arrays.stream(values()).map(VehicleCategory::getLabel).collect(Collectors.joining(", "))));
    }
}
