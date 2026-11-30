package br.com.smart_parking.access.core.port.out;

import br.com.smart_parking.access.core.domain.AllocatedSpace;
import br.com.smart_parking.access.core.domain.enums.PreferentialType;
import br.com.smart_parking.access.core.domain.enums.VehicleCategory;

import java.util.UUID;

public interface ParkingClientPortOut {

    AllocatedSpace allocateSpace(UUID parkingId, VehicleCategory category, boolean electric,
                                 PreferentialType preferentialType, boolean subscriber);

    void releaseSpace(UUID spaceId);
}
