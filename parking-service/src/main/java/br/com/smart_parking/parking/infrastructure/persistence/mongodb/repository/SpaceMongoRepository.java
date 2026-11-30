package br.com.smart_parking.parking.infrastructure.persistence.mongodb.repository;

import br.com.smart_parking.parking.infrastructure.persistence.mongodb.document.SpaceDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface SpaceMongoRepository extends MongoRepository<SpaceDocument, String> {

    List<SpaceDocument> findByParkingId(String parkingId);
}
