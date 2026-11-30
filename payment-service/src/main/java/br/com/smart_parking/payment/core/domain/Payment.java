package br.com.smart_parking.payment.core.domain;

import br.com.smart_parking.payment.core.domain.enums.PaymentMethod;
import br.com.smart_parking.payment.core.domain.enums.PaymentReferenceType;
import br.com.smart_parking.payment.core.domain.enums.PaymentStatus;
import br.com.smart_parking.payment.core.domain.exception.BusinessException;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@EqualsAndHashCode(of = "id")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Payment {

    private UUID id;
    private PaymentReferenceType referenceType;
    private UUID referenceId;
    private UUID customerId;
    private String description;
    private BigDecimal amount;
    private PaymentStatus status;
    private PaymentMethod method;
    private LocalDateTime createdAt;
    private LocalDateTime paidAt;
    private LocalDateTime canceledAt;

    public Payment(PaymentReferenceType referenceType, UUID referenceId, UUID customerId, String description, BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new BusinessException("O valor da cobrança deve ser maior que zero.");
        }
        this.id = UUID.randomUUID();
        this.referenceType = referenceType;
        this.referenceId = referenceId;
        this.customerId = customerId;
        this.description = description;
        this.amount = amount;
        this.status = PaymentStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public void confirm(PaymentMethod method) {
        if (status != PaymentStatus.PENDING) {
            throw new BusinessException("Somente cobranças pendentes podem ser pagas. Status atual: " + status.getLabel() + ".");
        }
        this.method = method;
        this.status = PaymentStatus.PAID;
        this.paidAt = LocalDateTime.now();
    }

    public void cancel() {
        if (status != PaymentStatus.PENDING) {
            throw new BusinessException("Somente cobranças pendentes podem ser canceladas. Status atual: " + status.getLabel() + ".");
        }
        this.status = PaymentStatus.CANCELED;
        this.canceledAt = LocalDateTime.now();
    }
}
