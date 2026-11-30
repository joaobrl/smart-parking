package br.com.smart_parking.parking.core.port.out;

import br.com.smart_parking.parking.core.domain.Parking;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ParkingPortOut {

    boolean existsByName(String name);

    boolean existsByNameAndIdNot(String name, UUID id);

    void save(Parking parking);

    Optional<Parking> findById(UUID id);

    List<Parking> findAll();
}
