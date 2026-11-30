package br.com.smart_parking.parking.infrastructure.mapper;

import br.com.smart_parking.parking.core.domain.Space;
import br.com.smart_parking.parking.infrastructure.persistence.mongodb.document.SpaceDocument;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class SpacePersistenceMapper {

    public Space toDomain(SpaceDocument document) {
        return new Space(
                UUID.fromString(document.getId()),
                document.getCode(),
                UUID.fromString(document.getParkingId()),
                document.getCategory(),
                document.isElectric(),
                document.getPreferentialType(),
                document.getStatus(),
                document.getCreatedAt(),
                document.getUpdatedAt()
        );
    }

    public SpaceDocument toDocument(Space space) {
        return new SpaceDocument(
                space.getId().toString(),
                space.getCode(),
                space.getParkingId().toString(),
                space.getCategory(),
                space.isElectric(),
                space.getPreferentialType(),
                space.getStatus(),
                space.getCreatedAt(),
                space.getUpdatedAt()
        );
    }
}
