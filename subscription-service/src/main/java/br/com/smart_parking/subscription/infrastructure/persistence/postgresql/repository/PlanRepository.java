package br.com.smart_parking.subscription.infrastructure.persistence.postgresql.repository;

import br.com.smart_parking.subscription.infrastructure.persistence.postgresql.entity.PlanEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PlanRepository extends JpaRepository<PlanEntity, UUID> {

    boolean existsByNameIgnoreCase(String name);
}
