package br.com.smart_parking.payment.core.application.service;

import br.com.smart_parking.payment.core.domain.Payment;
import br.com.smart_parking.payment.core.domain.enums.PaymentMethod;
import br.com.smart_parking.payment.core.domain.enums.PaymentReferenceType;
import br.com.smart_parking.payment.core.domain.enums.PaymentStatus;
import br.com.smart_parking.payment.core.domain.exception.NotFoundException;
import br.com.smart_parking.payment.core.mapper.PaymentWebMapper;
import br.com.smart_parking.payment.core.port.in.PaymentPortIn;
import br.com.smart_parking.payment.core.port.out.PaymentEventPortOut;
import br.com.smart_parking.payment.core.port.out.PaymentPortOut;
import br.com.smart_parking.payment.core.port.out.dto.PaymentResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService implements PaymentPortIn {

    private final PaymentPortOut paymentPortOut;
    private final PaymentEventPortOut paymentEventPortOut;
    private final PaymentWebMapper mapper;

    @Override
    public void createTicketCharge(UUID ticketId, String licensePlate, BigDecimal amount) {
        if (paymentPortOut.existsByReference(PaymentReferenceType.TICKET, ticketId)) {
            log.warn("Cobrança do ticket {} já existe. Evento ignorado.", ticketId);
            return;
        }
        var payment = new Payment(PaymentReferenceType.TICKET, ticketId, null,
                "Estacionamento avulso - placa " + licensePlate, amount);
        register(payment);
    }

    @Override
    public void createSubscriptionCharge(UUID subscriptionId, UUID customerId, BigDecimal amount) {
        if (paymentPortOut.existsByReference(PaymentReferenceType.SUBSCRIPTION, subscriptionId)) {
            log.warn("Cobrança da assinatura {} já existe. Evento ignorado.", subscriptionId);
            return;
        }
        var payment = new Payment(PaymentReferenceType.SUBSCRIPTION, subscriptionId, customerId,
                "Mensalidade da assinatura", amount);
        register(payment);
    }

    @Override
    public void cancelPendingCharges(PaymentReferenceType referenceType, UUID referenceId) {
        var pending = paymentPortOut.findByReferenceAndStatus(referenceType, referenceId, PaymentStatus.PENDING);
        pending.forEach(payment -> {
            payment.cancel();
            paymentPortOut.save(payment);
            log.info("Cobrança cancelada: id={}, referencia={}", payment.getId(), referenceId);
        });
    }

    @Override
    public List<PaymentResponseDto> listPayments(PaymentStatus status, PaymentReferenceType referenceType) {
        return paymentPortOut.findAll(status, referenceType).stream().map(mapper::toResponse).toList();
    }

    @Override
    public PaymentResponseDto findPayment(UUID id) {
        return mapper.toResponse(getPayment(id));
    }

    @Override
    public PaymentResponseDto confirmPayment(UUID id, PaymentMethod method) {
        var payment = getPayment(id);
        payment.confirm(method);
        paymentPortOut.save(payment);
        paymentEventPortOut.publishPaymentConfirmed(payment);
        log.info("Pagamento confirmado: id={}, forma={}, valor={}", id, method.getLabel(), payment.getAmount());
        return mapper.toResponse(payment);
    }

    @Override
    public PaymentResponseDto cancelPayment(UUID id) {
        var payment = getPayment(id);
        payment.cancel();
        paymentPortOut.save(payment);
        log.info("Cobrança cancelada manualmente: id={}", id);
        return mapper.toResponse(payment);
    }

    private void register(Payment payment) {
        paymentPortOut.save(payment);
        paymentEventPortOut.publishPaymentCreated(payment);
        log.info("Cobrança gerada: id={}, tipo={}, referencia={}, valor={}",
                payment.getId(), payment.getReferenceType().getLabel(), payment.getReferenceId(), payment.getAmount());
    }

    private Payment getPayment(UUID id) {
        return paymentPortOut.findById(id)
                .orElseThrow(() -> new NotFoundException("Pagamento com id " + id + " não encontrado."));
    }
}
