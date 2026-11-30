package br.com.smart_parking.parking.core.domain;

import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.SpaceStatus;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;

import java.util.UUID;

public record SpaceFilter(
        UUID parkingId,
        VehicleCategory category,
        SpaceStatus status,
        Boolean electric,
        PreferentialType preferentialType
) {
}
