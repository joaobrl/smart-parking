package br.com.smart_parking.parking.infrastructure.adapters;

import br.com.smart_parking.parking.core.domain.Parking;
import br.com.smart_parking.parking.core.port.out.ParkingPortOut;
import br.com.smart_parking.parking.infrastructure.mapper.ParkingPersistenceMapper;
import br.com.smart_parking.parking.infrastructure.persistence.mongodb.repository.ParkingMongoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ParkingMongoAdapter implements ParkingPortOut {

    private final ParkingMongoRepository repository;
    private final ParkingPersistenceMapper mapper;

    @Override
    public boolean existsByName(String name) {
        return repository.existsByNameIgnoreCase(name);
    }

    @Override
    public boolean existsByNameAndIdNot(String name, UUID id) {
        return repository.existsByNameIgnoreCaseAndIdNot(name, id.toString());
    }

    @Override
    public void save(Parking parking) {
        repository.save(mapper.toDocument(parking));
    }

    @Override
    public Optional<Parking> findById(UUID id) {
        return repository.findById(id.toString()).map(mapper::toDomain);
    }

    @Override
    public List<Parking> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }
}
