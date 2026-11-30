package br.com.smart_parking.payment.core.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum PaymentMethod {

    PIX("PIX"),
    CREDIT_CARD("CARTAO_CREDITO"),
    DEBIT_CARD("CARTAO_DEBITO");

    @JsonValue
    private final String label;

    @JsonCreator
    public static PaymentMethod fromLabel(String value) {
        return Arrays.stream(values())
                .filter(method -> method.label.equalsIgnoreCase(value) || method.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Forma de pagamento inválida: " + value
                        + ". Valores aceitos: PIX, CARTAO_CREDITO, CARTAO_DEBITO"));
    }
}
