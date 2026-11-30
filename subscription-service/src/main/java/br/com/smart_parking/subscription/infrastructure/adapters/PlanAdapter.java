package br.com.smart_parking.subscription.infrastructure.adapters;

import br.com.smart_parking.subscription.core.domain.Plan;
import br.com.smart_parking.subscription.core.port.out.PlanPortOut;
import br.com.smart_parking.subscription.infrastructure.mapper.SubscriptionPersistenceMapper;
import br.com.smart_parking.subscription.infrastructure.persistence.postgresql.repository.PlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PlanAdapter implements PlanPortOut {

    private final PlanRepository repository;
    private final SubscriptionPersistenceMapper mapper;

    @Override
    public void save(Plan plan) {
        repository.save(mapper.toEntity(plan));
    }

    @Override
    public Optional<Plan> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Plan> findAll() {
        return repository.findAll(Sort.by("category", "electric", "name")).stream().map(mapper::toDomain).toList();
    }

    @Override
    public boolean existsByName(String name) {
        return repository.existsByNameIgnoreCase(name);
    }
}
