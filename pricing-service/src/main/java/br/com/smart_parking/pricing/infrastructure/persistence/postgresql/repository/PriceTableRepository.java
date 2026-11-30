package br.com.smart_parking.pricing.infrastructure.persistence.postgresql.repository;

import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;
import br.com.smart_parking.pricing.infrastructure.persistence.postgresql.entity.PriceTableEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PriceTableRepository extends JpaRepository<PriceTableEntity, UUID> {

    Optional<PriceTableEntity> findByCategoryAndElectric(VehicleCategory category, boolean electric);
}
