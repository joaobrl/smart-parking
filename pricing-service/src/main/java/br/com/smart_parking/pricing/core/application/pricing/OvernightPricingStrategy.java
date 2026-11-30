package br.com.smart_parking.pricing.core.application.pricing;

import br.com.smart_parking.pricing.core.domain.PriceTable;
import br.com.smart_parking.pricing.core.domain.PricingContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Applies when the stay covers at least one full overnight window: each covered night
 * costs the overnight price and the minutes outside those windows are charged by fraction.
 */
@Component
@RequiredArgsConstructor
public class OvernightPricingStrategy implements PricingStrategy {

    private final HourlyPricingStrategy hourlyPricingStrategy;

    @Override
    public String name() {
        return "PERNOITE";
    }

    @Override
    public boolean applies(PricingContext context, PriceTable table) {
        return coveredNights(context, table).nights() > 0;
    }

    @Override
    public BigDecimal calculate(PricingContext context, PriceTable table) {
        var covered = coveredNights(context, table);
        long remainingMinutes = context.durationInMinutes() - covered.minutes();
        BigDecimal overnight = table.getOvernightPrice().multiply(BigDecimal.valueOf(covered.nights()));
        return overnight.add(hourlyPricingStrategy.chargeMinutes(remainingMinutes, table)).setScale(2, RoundingMode.HALF_UP);
    }

    private CoveredNights coveredNights(PricingContext context, PriceTable table) {
        long nights = 0;
        long minutes = 0;
        boolean crossesMidnight = table.getOvernightStart().isAfter(table.getOvernightEnd());

        LocalDate day = context.entryTime().toLocalDate().minusDays(1);
        LocalDate lastDay = context.exitTime().toLocalDate();
        while (!day.isAfter(lastDay)) {
            LocalDateTime windowStart = day.atTime(table.getOvernightStart());
            LocalDateTime windowEnd = crossesMidnight
                    ? day.plusDays(1).atTime(table.getOvernightEnd())
                    : day.atTime(table.getOvernightEnd());
            if (!windowStart.isBefore(context.entryTime()) && !windowEnd.isAfter(context.exitTime())) {
                nights++;
                minutes += Duration.between(windowStart, windowEnd).toMinutes();
            }
            day = day.plusDays(1);
        }
        return new CoveredNights(nights, minutes);
    }

    private record CoveredNights(long nights, long minutes) {
    }
}
