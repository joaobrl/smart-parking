package br.com.smart_parking.access.core.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum PaymentModel {

    SUBSCRIPTION("ASSINATURA"),
    PAY_PER_USE("AVULSO");

    @JsonValue
    private final String label;

    @JsonCreator
    public static PaymentModel fromLabel(String value) {
        return Arrays.stream(values())
                .filter(model -> model.label.equalsIgnoreCase(value) || model.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Modalidade de pagamento inválida: " + value));
    }
}
