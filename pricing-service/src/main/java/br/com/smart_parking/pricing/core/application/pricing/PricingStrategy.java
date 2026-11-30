package br.com.smart_parking.pricing.core.application.pricing;

import br.com.smart_parking.pricing.core.domain.PriceTable;
import br.com.smart_parking.pricing.core.domain.PricingContext;

import java.math.BigDecimal;

public interface PricingStrategy {

    String name();

    boolean applies(PricingContext context, PriceTable table);

    BigDecimal calculate(PricingContext context, PriceTable table);
}
