package br.com.smart_parking.parking.infrastructure.persistence.mongodb.repository;

import br.com.smart_parking.parking.infrastructure.persistence.mongodb.document.ParkingDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ParkingMongoRepository extends MongoRepository<ParkingDocument, String> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, String id);
}
