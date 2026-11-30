package br.com.smart_parking.parking.infrastructure.adapters;

import br.com.smart_parking.parking.core.domain.Space;
import br.com.smart_parking.parking.core.domain.SpaceFilter;
import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.SpaceStatus;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;
import br.com.smart_parking.parking.core.port.out.SpacePortOut;
import br.com.smart_parking.parking.infrastructure.mapper.SpacePersistenceMapper;
import br.com.smart_parking.parking.infrastructure.persistence.mongodb.document.SpaceDocument;
import br.com.smart_parking.parking.infrastructure.persistence.mongodb.repository.SpaceMongoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class SpaceMongoAdapter implements SpacePortOut {

    private final SpaceMongoRepository repository;
    private final MongoTemplate mongoTemplate;
    private final SpacePersistenceMapper mapper;

    @Override
    public List<Space> saveAll(List<Space> spaces) {
        var documents = spaces.stream().map(mapper::toDocument).toList();
        return repository.saveAll(documents).stream().map(mapper::toDomain).toList();
    }

    @Override
    public Space save(Space space) {
        return mapper.toDomain(repository.save(mapper.toDocument(space)));
    }

    @Override
    public Optional<Space> findById(UUID id) {
        return repository.findById(id.toString()).map(mapper::toDomain);
    }

    @Override
    public List<Space> findAll(SpaceFilter filter) {
        Query query = new Query();
        if (filter.parkingId() != null) {
            query.addCriteria(Criteria.where("parkingId").is(filter.parkingId().toString()));
        }
        if (filter.category() != null) {
            query.addCriteria(Criteria.where("category").is(filter.category()));
        }
        if (filter.status() != null) {
            query.addCriteria(Criteria.where("status").is(filter.status()));
        }
        if (filter.electric() != null) {
            query.addCriteria(Criteria.where("electric").is(filter.electric()));
        }
        if (filter.preferentialType() != null) {
            query.addCriteria(Criteria.where("preferentialType").is(filter.preferentialType()));
        }
        query.with(Sort.by("code"));
        return mongoTemplate.find(query, SpaceDocument.class).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Space> findByParkingId(UUID parkingId) {
        return repository.findByParkingId(parkingId.toString()).stream().map(mapper::toDomain).toList();
    }

    @Override
    public long countActive(UUID parkingId, VehicleCategory category) {
        Query query = new Query(Criteria.where("parkingId").is(parkingId.toString())
                .and("category").is(category)
                .and("status").ne(SpaceStatus.INACTIVE));
        return mongoTemplate.count(query, SpaceDocument.class);
    }

    @Override
    public long countAvailable(UUID parkingId, VehicleCategory category) {
        Query query = new Query(Criteria.where("parkingId").is(parkingId.toString())
                .and("category").is(category)
                .and("status").is(SpaceStatus.AVAILABLE));
        return mongoTemplate.count(query, SpaceDocument.class);
    }

    @Override
    public Optional<Space> occupyFirstAvailable(UUID parkingId, VehicleCategory category, boolean electric,
                                                PreferentialType preferentialType) {
        Query query = new Query(Criteria.where("parkingId").is(parkingId.toString())
                .and("category").is(category)
                .and("electric").is(electric)
                .and("preferentialType").is(preferentialType)
                .and("status").is(SpaceStatus.AVAILABLE))
                .with(Sort.by("code"));
        Update update = new Update()
                .set("status", SpaceStatus.OCCUPIED)
                .set("updatedAt", LocalDateTime.now());
        SpaceDocument document = mongoTemplate.findAndModify(query, update,
                FindAndModifyOptions.options().returnNew(true), SpaceDocument.class);
        return Optional.ofNullable(document).map(mapper::toDomain);
    }
}
