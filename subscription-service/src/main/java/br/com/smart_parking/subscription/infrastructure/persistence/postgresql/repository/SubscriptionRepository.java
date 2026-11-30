package br.com.smart_parking.subscription.infrastructure.persistence.postgresql.repository;

import br.com.smart_parking.subscription.core.domain.enums.SubscriptionStatus;
import br.com.smart_parking.subscription.infrastructure.persistence.postgresql.entity.SubscriptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface SubscriptionRepository extends JpaRepository<SubscriptionEntity, UUID>, JpaSpecificationExecutor<SubscriptionEntity> {

    @Query("select s from SubscriptionEntity s join s.licensePlates p where p = :plate and s.status = :status")
    List<SubscriptionEntity> findByLicensePlateAndStatus(@Param("plate") String licensePlate,
                                                         @Param("status") SubscriptionStatus status);

    @Query("select count(s) > 0 from SubscriptionEntity s join s.licensePlates p where p = :plate and s.status in :statuses")
    boolean existsByLicensePlateAndStatusIn(@Param("plate") String licensePlate,
                                            @Param("statuses") Collection<SubscriptionStatus> statuses);

    List<SubscriptionEntity> findByStatusAndEndDateBefore(SubscriptionStatus status, LocalDate date);
}
