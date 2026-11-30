package br.com.smart_parking.pricing.core.domain;

import java.math.BigDecimal;

public record PriceCalculation(
        BigDecimal amount,
        String strategy,
        long durationInMinutes
) {
}
