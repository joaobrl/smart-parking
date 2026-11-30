package br.com.smart_parking.parking.core.domain;

import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;
import br.com.smart_parking.parking.core.domain.exception.BusinessException;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class QuotaPolicyTest {

    @Test
    void shouldRejectSeniorPercentageBelowLegalMinimum() {
        assertThrows(BusinessException.class, () -> new QuotaPolicy(4, 2, 0, 0));
    }

    @Test
    void shouldRejectDisabledPercentageBelowLegalMinimum() {
        assertThrows(BusinessException.class, () -> new QuotaPolicy(5, 1, 0, 0));
    }

    @Test
    void shouldRequireAtLeastOneDisabledSpaceWhenParkingHasSpaces() {
        var policy = QuotaPolicy.defaultPolicy();

        assertEquals(1, policy.requiredDisabledSpaces(10));
        assertEquals(0, policy.requiredDisabledSpaces(0));
        assertEquals(3, policy.requiredDisabledSpaces(101));
    }

    @Test
    void shouldRoundRequiredSpacesUp() {
        var policy = new QuotaPolicy(5, 2, 10, 20);

        assertEquals(1, policy.requiredSeniorSpaces(10));
        assertEquals(5, policy.requiredSeniorSpaces(100));
        assertEquals(2, policy.requiredElectricSpaces(11));
        assertEquals(3, policy.reservedForSubscribers(11));
    }

    @Test
    void shouldEvaluateComplianceIgnoringInactiveSpaces() {
        UUID parkingId = UUID.randomUUID();
        var senior = new Space("A1", parkingId, VehicleCategory.CAR, false, PreferentialType.SENIOR);
        var disabled = new Space("A2", parkingId, VehicleCategory.CAR, false, PreferentialType.DISABLED);
        var inactive = new Space("A3", parkingId, VehicleCategory.CAR, false, PreferentialType.NONE);
        inactive.inactivate();

        var compliance = QuotaCompliance.evaluate(parkingId, QuotaPolicy.defaultPolicy(), List.of(senior, disabled, inactive));

        assertEquals(2, compliance.totalSpaces());
        assertTrue(compliance.compliant());
    }

    @Test
    void shouldFlagNonCompliantParkingWithoutPreferentialSpaces() {
        UUID parkingId = UUID.randomUUID();
        var space = new Space("A1", parkingId, VehicleCategory.CAR, false, PreferentialType.NONE);

        var compliance = QuotaCompliance.evaluate(parkingId, QuotaPolicy.defaultPolicy(), List.of(space));

        assertFalse(compliance.compliant());
    }
}
