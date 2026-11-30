package br.com.smart_parking.payment.core.port.out;

import br.com.smart_parking.payment.core.domain.Payment;
import br.com.smart_parking.payment.core.domain.enums.PaymentReferenceType;
import br.com.smart_parking.payment.core.domain.enums.PaymentStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PaymentPortOut {

    void save(Payment payment);

    Optional<Payment> findById(UUID id);

    List<Payment> findAll(PaymentStatus status, PaymentReferenceType referenceType);

    boolean existsByReference(PaymentReferenceType referenceType, UUID referenceId);

    List<Payment> findByReferenceAndStatus(PaymentReferenceType referenceType, UUID referenceId, PaymentStatus status);
}
