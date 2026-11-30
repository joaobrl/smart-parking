package br.com.smart_parking.subscription.core.port.out;

import br.com.smart_parking.subscription.core.domain.Plan;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PlanPortOut {

    void save(Plan plan);

    Optional<Plan> findById(UUID id);

    List<Plan> findAll();

    boolean existsByName(String name);
}
