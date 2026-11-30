package br.com.smart_parking.subscription.infrastructure.adapters;

import br.com.smart_parking.subscription.core.domain.Subscription;
import br.com.smart_parking.subscription.core.domain.enums.SubscriptionStatus;
import br.com.smart_parking.subscription.core.port.out.SubscriptionPortOut;
import br.com.smart_parking.subscription.infrastructure.mapper.SubscriptionPersistenceMapper;
import br.com.smart_parking.subscription.infrastructure.persistence.postgresql.entity.SubscriptionEntity;
import br.com.smart_parking.subscription.infrastructure.persistence.postgresql.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class SubscriptionAdapter implements SubscriptionPortOut {

    private final SubscriptionRepository repository;
    private final SubscriptionPersistenceMapper mapper;

    @Override
    public void save(Subscription subscription) {
        repository.save(mapper.toEntity(subscription));
    }

    @Override
    public Optional<Subscription> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Subscription> findAll(UUID customerId, SubscriptionStatus status) {
        Specification<SubscriptionEntity> spec = (root, query, builder) -> builder.and(
                customerId == null ? builder.conjunction() : builder.equal(root.get("customerId"), customerId),
                status == null ? builder.conjunction() : builder.equal(root.get("status"), status));
        return repository.findAll(spec, Sort.by(Sort.Direction.DESC, "createdAt")).stream().map(mapper::toDomain).toList();
    }

    @Override
    public Optional<Subscription> findByLicensePlateAndStatus(String licensePlate, SubscriptionStatus status) {
        return repository.findByLicensePlateAndStatus(licensePlate, status).stream().findFirst().map(mapper::toDomain);
    }

    @Override
    public boolean existsByLicensePlateAndStatusIn(String licensePlate, Collection<SubscriptionStatus> statuses) {
        return repository.existsByLicensePlateAndStatusIn(licensePlate, statuses);
    }

    @Override
    public List<Subscription> findActiveEndingBefore(LocalDate date) {
        return repository.findByStatusAndEndDateBefore(SubscriptionStatus.ACTIVE, date).stream().map(mapper::toDomain).toList();
    }
}
