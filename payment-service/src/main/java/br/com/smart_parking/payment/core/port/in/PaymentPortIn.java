package br.com.smart_parking.payment.core.port.in;

import br.com.smart_parking.payment.core.domain.enums.PaymentMethod;
import br.com.smart_parking.payment.core.domain.enums.PaymentReferenceType;
import br.com.smart_parking.payment.core.domain.enums.PaymentStatus;
import br.com.smart_parking.payment.core.port.out.dto.PaymentResponseDto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface PaymentPortIn {

    void createTicketCharge(UUID ticketId, String licensePlate, BigDecimal amount);

    void createSubscriptionCharge(UUID subscriptionId, UUID customerId, BigDecimal amount);

    void cancelPendingCharges(PaymentReferenceType referenceType, UUID referenceId);

    List<PaymentResponseDto> listPayments(PaymentStatus status, PaymentReferenceType referenceType);

    PaymentResponseDto findPayment(UUID id);

    PaymentResponseDto confirmPayment(UUID id, PaymentMethod method);

    PaymentResponseDto cancelPayment(UUID id);
}
