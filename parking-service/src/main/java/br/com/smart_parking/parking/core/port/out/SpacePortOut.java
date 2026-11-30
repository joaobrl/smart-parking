package br.com.smart_parking.parking.core.port.out;

import br.com.smart_parking.parking.core.domain.Space;
import br.com.smart_parking.parking.core.domain.SpaceFilter;
import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpacePortOut {

    List<Space> saveAll(List<Space> spaces);

    Space save(Space space);

    Optional<Space> findById(UUID id);

    List<Space> findAll(SpaceFilter filter);

    List<Space> findByParkingId(UUID parkingId);

    long countActive(UUID parkingId, VehicleCategory category);

    long countAvailable(UUID parkingId, VehicleCategory category);

    /**
     * Atomically switches the first available matching space to occupied.
     */
    Optional<Space> occupyFirstAvailable(UUID parkingId, VehicleCategory category, boolean electric, PreferentialType preferentialType);
}
