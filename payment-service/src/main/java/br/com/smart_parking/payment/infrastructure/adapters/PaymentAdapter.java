package br.com.smart_parking.payment.infrastructure.adapters;

import br.com.smart_parking.payment.core.domain.Payment;
import br.com.smart_parking.payment.core.domain.enums.PaymentReferenceType;
import br.com.smart_parking.payment.core.domain.enums.PaymentStatus;
import br.com.smart_parking.payment.core.port.out.PaymentPortOut;
import br.com.smart_parking.payment.infrastructure.mapper.PaymentPersistenceMapper;
import br.com.smart_parking.payment.infrastructure.persistence.postgresql.entity.PaymentEntity;
import br.com.smart_parking.payment.infrastructure.persistence.postgresql.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PaymentAdapter implements PaymentPortOut {

    private final PaymentRepository repository;
    private final PaymentPersistenceMapper mapper;

    @Override
    public void save(Payment payment) {
        repository.save(mapper.toEntity(payment));
    }

    @Override
    public Optional<Payment> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Payment> findAll(PaymentStatus status, PaymentReferenceType referenceType) {
        Specification<PaymentEntity> spec = (root, query, builder) -> builder.and(
                status == null ? builder.conjunction() : builder.equal(root.get("status"), status),
                referenceType == null ? builder.conjunction() : builder.equal(root.get("referenceType"), referenceType));
        return repository.findAll(spec, Sort.by(Sort.Direction.DESC, "createdAt")).stream().map(mapper::toDomain).toList();
    }

    @Override
    public boolean existsByReference(PaymentReferenceType referenceType, UUID referenceId) {
        return repository.existsByReferenceTypeAndReferenceId(referenceType, referenceId);
    }

    @Override
    public List<Payment> findByReferenceAndStatus(PaymentReferenceType referenceType, UUID referenceId, PaymentStatus status) {
        return repository.findByReferenceTypeAndReferenceIdAndStatus(referenceType, referenceId, status)
                .stream().map(mapper::toDomain).toList();
    }
}
