package br.com.smart_parking.pricing.core.application.pricing;

import br.com.smart_parking.pricing.core.domain.PriceTable;
import br.com.smart_parking.pricing.core.domain.PricingContext;
import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;
import br.com.smart_parking.pricing.core.domain.exception.BusinessException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TicketPricingServiceTest {

    private static final LocalDateTime DAY = LocalDateTime.of(2026, 11, 30, 0, 0);

    private TicketPricingService service;
    private PriceTable table;

    @BeforeEach
    void setUp() {
        var hourly = new HourlyPricingStrategy();
        service = new TicketPricingService(List.of(hourly, new OvernightPricingStrategy(hourly)));
        table = new PriceTable(VehicleCategory.CAR, false, new BigDecimal("4.00"), 15, 15,
                new BigDecimal("60.00"), new BigDecimal("35.00"), LocalTime.of(22, 0), LocalTime.of(6, 0));
    }

    private PricingContext stay(LocalDateTime entry, LocalDateTime exit) {
        return new PricingContext(VehicleCategory.CAR, false, entry, exit);
    }

    @Test
    void shouldBeFreeWithinTolerance() {
        var result = service.calculatePrice(stay(DAY.withHour(10), DAY.withHour(10).plusMinutes(15)), table);

        assertEquals(new BigDecimal("0.00"), result.amount());
        assertEquals("TOLERANCIA", result.strategy());
    }

    @Test
    void shouldChargeEachStartedFraction() {
        var result = service.calculatePrice(stay(DAY.withHour(10), DAY.withHour(10).plusMinutes(20)), table);

        assertEquals(new BigDecimal("8.00"), result.amount());
        assertEquals("FRACAO", result.strategy());
    }

    @Test
    void shouldChargeOneHourAsFourFractions() {
        var result = service.calculatePrice(stay(DAY.withHour(10), DAY.withHour(11)), table);

        assertEquals(new BigDecimal("16.00"), result.amount());
    }

    @Test
    void shouldCapDailyAmount() {
        var result = service.calculatePrice(stay(DAY.withHour(8), DAY.withHour(18)), table);

        assertEquals(new BigDecimal("60.00"), result.amount());
        assertEquals("FRACAO", result.strategy());
    }

    @Test
    void shouldApplyOvernightWhenCheaper() {
        var entry = DAY.withHour(21).withMinute(45);
        var exit = DAY.plusDays(1).withHour(6).withMinute(15);

        var result = service.calculatePrice(stay(entry, exit), table);

        assertEquals(new BigDecimal("43.00"), result.amount());
        assertEquals("PERNOITE", result.strategy());
    }

    @Test
    void shouldKeepFractionChargeWhenOvernightIsMoreExpensive() {
        var result = service.calculatePrice(stay(DAY.withHour(8), DAY.plusDays(1).withHour(9)), table);

        assertEquals(new BigDecimal("76.00"), result.amount());
        assertEquals("FRACAO", result.strategy());
    }

    @Test
    void shouldRejectExitBeforeEntry() {
        assertThrows(BusinessException.class, () -> stay(DAY.withHour(10), DAY.withHour(9)));
    }
}
