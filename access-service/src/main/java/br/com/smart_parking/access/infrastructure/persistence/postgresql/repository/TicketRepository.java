package br.com.smart_parking.access.infrastructure.persistence.postgresql.repository;

import br.com.smart_parking.access.core.domain.enums.TicketStatus;
import br.com.smart_parking.access.infrastructure.persistence.postgresql.entity.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Collection;
import java.util.UUID;

public interface TicketRepository extends JpaRepository<TicketEntity, UUID>, JpaSpecificationExecutor<TicketEntity> {

    boolean existsByLicensePlateInAndStatus(Collection<String> licensePlates, TicketStatus status);
}
