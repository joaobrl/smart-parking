package br.com.smart_parking.subscription.core.domain;

import br.com.smart_parking.subscription.core.domain.enums.SubscriptionStatus;
import br.com.smart_parking.subscription.core.domain.enums.VehicleCategory;
import br.com.smart_parking.subscription.core.domain.exception.BusinessException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SubscriptionTest {

    private static final LocalDate START = LocalDate.of(2026, 11, 30);

    private final Plan plan = new Plan("Carro mensal", VehicleCategory.CAR, false, new BigDecimal("350.00"));

    @Test
    void shouldCreateActiveSubscriptionForOneMonth() {
        var subscription = Subscription.create(UUID.randomUUID(), plan, List.of("abc-1234"), START);

        assertEquals(SubscriptionStatus.ACTIVE, subscription.getStatus());
        assertEquals(List.of("ABC1234"), subscription.getLicensePlates());
        assertEquals(LocalDate.of(2026, 12, 30), subscription.getEndDate());
        assertEquals(VehicleCategory.CAR, subscription.getCategory());
    }

    @Test
    void shouldRejectMoreThanTwoPlates() {
        assertThrows(BusinessException.class,
                () -> Subscription.create(UUID.randomUUID(), plan, List.of("ABC1234", "DEF5678", "GHI9012"), START));
    }

    @Test
    void shouldIgnoreDuplicatedPlates() {
        var subscription = Subscription.create(UUID.randomUUID(), plan, List.of("ABC1234", "ABC-1234"), START);

        assertEquals(List.of("ABC1234"), subscription.getLicensePlates());
    }

    @Test
    void shouldRejectInactivePlan() {
        plan.deactivate();

        assertThrows(BusinessException.class, () -> Subscription.create(UUID.randomUUID(), plan, List.of("ABC1234"), START));
    }

    @Test
    void shouldExpireOnlyAfterEndDate() {
        var subscription = Subscription.create(UUID.randomUUID(), plan, List.of("ABC1234"), START);

        assertFalse(subscription.expireIfDue(subscription.getEndDate()));
        assertTrue(subscription.expireIfDue(subscription.getEndDate().plusDays(1)));
        assertEquals(SubscriptionStatus.EXPIRED, subscription.getStatus());
    }

    @Test
    void shouldNotCancelTwice() {
        var subscription = Subscription.create(UUID.randomUUID(), plan, List.of("ABC1234"), START);
        subscription.cancel();

        assertThrows(BusinessException.class, subscription::cancel);
    }
}
