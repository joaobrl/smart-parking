package br.com.smart_parking.payment.core.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum PaymentStatus {

    PENDING("PENDENTE"),
    PAID("PAGO"),
    CANCELED("CANCELADO");

    @JsonValue
    private final String label;

    @JsonCreator
    public static PaymentStatus fromLabel(String value) {
        return Arrays.stream(values())
                .filter(status -> status.label.equalsIgnoreCase(value) || status.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Status de pagamento inválido: " + value + ". Valores aceitos: PENDENTE, PAGO, CANCELADO"));
    }
}
