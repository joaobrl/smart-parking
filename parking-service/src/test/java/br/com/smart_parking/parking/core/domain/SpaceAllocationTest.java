package br.com.smart_parking.parking.core.domain;

import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SpaceAllocationTest {

    @Test
    void shouldOnlyOfferRegularSpacesToCommonVehicle() {
        var allocation = new SpaceAllocation(UUID.randomUUID(), VehicleCategory.CAR, false, null, false);

        assertEquals(List.of(new SpaceAllocation.SpaceProfile(false, PreferentialType.NONE)), allocation.compatibleProfiles());
    }

    @Test
    void shouldPreferChargingSpaceForElectricVehicle() {
        var allocation = new SpaceAllocation(UUID.randomUUID(), VehicleCategory.CAR, true, PreferentialType.NONE, false);

        assertEquals(List.of(
                new SpaceAllocation.SpaceProfile(true, PreferentialType.NONE),
                new SpaceAllocation.SpaceProfile(false, PreferentialType.NONE)
        ), allocation.compatibleProfiles());
    }

    @Test
    void shouldPreferPreferentialSpaceForSeniorDriver() {
        var allocation = new SpaceAllocation(UUID.randomUUID(), VehicleCategory.CAR, false, PreferentialType.SENIOR, false);

        assertEquals(List.of(
                new SpaceAllocation.SpaceProfile(false, PreferentialType.SENIOR),
                new SpaceAllocation.SpaceProfile(false, PreferentialType.NONE)
        ), allocation.compatibleProfiles());
    }
}
