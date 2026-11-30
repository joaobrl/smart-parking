package br.com.smart_parking.access.core.domain;

import java.math.BigDecimal;

public record PriceQuote(
        BigDecimal amount,
        String rule
) {
}
