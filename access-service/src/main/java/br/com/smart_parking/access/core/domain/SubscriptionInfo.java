package br.com.smart_parking.access.core.domain;

import br.com.smart_parking.access.core.domain.enums.VehicleCategory;

import java.util.List;
import java.util.UUID;

public record SubscriptionInfo(
        UUID subscriptionId,
        VehicleCategory category,
        boolean electric,
        List<String> licensePlates
) {

    public boolean covers(VehicleCategory vehicleCategory) {
        return category == vehicleCategory;
    }

    public List<String> otherPlates(String licensePlate) {
        return licensePlates.stream().filter(plate -> !plate.equals(licensePlate)).toList();
    }
}
