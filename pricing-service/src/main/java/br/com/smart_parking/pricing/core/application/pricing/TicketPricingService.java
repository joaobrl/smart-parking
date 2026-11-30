package br.com.smart_parking.pricing.core.application.pricing;

import br.com.smart_parking.pricing.core.domain.PriceCalculation;
import br.com.smart_parking.pricing.core.domain.PriceTable;
import br.com.smart_parking.pricing.core.domain.PricingContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;

/**
 * Applies the tolerance and picks the cheapest applicable strategy for the customer.
 */
@Service
@RequiredArgsConstructor
public class TicketPricingService {

    static final String TOLERANCE = "TOLERANCIA";

    private final List<PricingStrategy> strategies;

    public PriceCalculation calculatePrice(PricingContext context, PriceTable table) {
        long minutes = context.durationInMinutes();
        if (minutes <= table.getToleranceMinutes()) {
            return new PriceCalculation(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP), TOLERANCE, minutes);
        }
        return strategies.stream()
                .filter(strategy -> strategy.applies(context, table))
                .map(strategy -> new PriceCalculation(strategy.calculate(context, table), strategy.name(), minutes))
                .min(Comparator.comparing(PriceCalculation::amount))
                .orElseThrow(() -> new IllegalStateException("No pricing strategy applies"));
    }
}
