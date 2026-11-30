package br.com.smart_parking.payment.core.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum PaymentReferenceType {

    TICKET("TICKET"),
    SUBSCRIPTION("ASSINATURA");

    @JsonValue
    private final String label;

    @JsonCreator
    public static PaymentReferenceType fromLabel(String value) {
        return Arrays.stream(values())
                .filter(type -> type.label.equalsIgnoreCase(value) || type.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Tipo de cobrança inválido: " + value + ". Valores aceitos: TICKET, ASSINATURA"));
    }
}
