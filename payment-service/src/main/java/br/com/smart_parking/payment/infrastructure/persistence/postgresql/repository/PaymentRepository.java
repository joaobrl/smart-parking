package br.com.smart_parking.payment.infrastructure.persistence.postgresql.repository;

import br.com.smart_parking.payment.core.domain.enums.PaymentReferenceType;
import br.com.smart_parking.payment.core.domain.enums.PaymentStatus;
import br.com.smart_parking.payment.infrastructure.persistence.postgresql.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<PaymentEntity, UUID>, JpaSpecificationExecutor<PaymentEntity> {

    boolean existsByReferenceTypeAndReferenceId(PaymentReferenceType referenceType, UUID referenceId);

    List<PaymentEntity> findByReferenceTypeAndReferenceIdAndStatus(PaymentReferenceType referenceType, UUID referenceId,
                                                                   PaymentStatus status);
}
