package br.com.smart_parking.payment.infrastructure.mapper;

import br.com.smart_parking.payment.core.domain.Payment;
import br.com.smart_parking.payment.infrastructure.persistence.postgresql.entity.PaymentEntity;
import org.springframework.stereotype.Component;

@Component
public class PaymentPersistenceMapper {

    public PaymentEntity toEntity(Payment payment) {
        var entity = new PaymentEntity();
        entity.setId(payment.getId());
        entity.setReferenceType(payment.getReferenceType());
        entity.setReferenceId(payment.getReferenceId());
        entity.setCustomerId(payment.getCustomerId());
        entity.setDescription(payment.getDescription());
        entity.setAmount(payment.getAmount());
        entity.setStatus(payment.getStatus());
        entity.setMethod(payment.getMethod());
        entity.setCreatedAt(payment.getCreatedAt());
        entity.setPaidAt(payment.getPaidAt());
        entity.setCanceledAt(payment.getCanceledAt());
        return entity;
    }

    public Payment toDomain(PaymentEntity entity) {
        return new Payment(
                entity.getId(),
                entity.getReferenceType(),
                entity.getReferenceId(),
                entity.getCustomerId(),
                entity.getDescription(),
                entity.getAmount(),
                entity.getStatus(),
                entity.getMethod(),
                entity.getCreatedAt(),
                entity.getPaidAt(),
                entity.getCanceledAt()
        );
    }
}
