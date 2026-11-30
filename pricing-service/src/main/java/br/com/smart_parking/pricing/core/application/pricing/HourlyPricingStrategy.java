package br.com.smart_parking.pricing.core.application.pricing;

import br.com.smart_parking.pricing.core.domain.PriceTable;
import br.com.smart_parking.pricing.core.domain.PricingContext;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Charges each started fraction. Every 24h block is capped by the daily cap.
 */
@Component
public class HourlyPricingStrategy implements PricingStrategy {

    static final long MINUTES_PER_DAY = 24 * 60;

    @Override
    public String name() {
        return "FRACAO";
    }

    @Override
    public boolean applies(PricingContext context, PriceTable table) {
        return true;
    }

    @Override
    public BigDecimal calculate(PricingContext context, PriceTable table) {
        return chargeMinutes(context.durationInMinutes(), table);
    }

    public BigDecimal chargeMinutes(long minutes, PriceTable table) {
        if (minutes <= 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        long fullDays = minutes / MINUTES_PER_DAY;
        long remainder = minutes % MINUTES_PER_DAY;

        BigDecimal total = table.getDailyCap().multiply(BigDecimal.valueOf(fullDays));
        if (remainder > 0) {
            long fractions = (long) Math.ceil((double) remainder / table.getFractionMinutes());
            BigDecimal partial = table.getFractionPrice().multiply(BigDecimal.valueOf(fractions));
            total = total.add(partial.min(table.getDailyCap()));
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }
}
