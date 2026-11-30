package br.com.smart_parking.payment.core.application.service;

import br.com.smart_parking.payment.core.domain.Payment;
import br.com.smart_parking.payment.core.domain.enums.PaymentMethod;
import br.com.smart_parking.payment.core.domain.enums.PaymentReferenceType;
import br.com.smart_parking.payment.core.domain.enums.PaymentStatus;
import br.com.smart_parking.payment.core.domain.exception.BusinessException;
import br.com.smart_parking.payment.core.mapper.PaymentWebMapper;
import br.com.smart_parking.payment.core.port.out.PaymentEventPortOut;
import br.com.smart_parking.payment.core.port.out.PaymentPortOut;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentPortOut paymentPortOut;
    @Mock
    private PaymentEventPortOut paymentEventPortOut;
    @Mock
    private PaymentWebMapper mapper;

    @InjectMocks
    private PaymentService service;

    @Test
    void shouldCreatePendingChargeForTicket() {
        UUID ticketId = UUID.randomUUID();
        given(paymentPortOut.existsByReference(PaymentReferenceType.TICKET, ticketId)).willReturn(false);

        service.createTicketCharge(ticketId, "ABC1234", new BigDecimal("16.00"));

        var captor = ArgumentCaptor.forClass(Payment.class);
        then(paymentPortOut).should().save(captor.capture());
        assertEquals(PaymentStatus.PENDING, captor.getValue().getStatus());
        assertEquals(new BigDecimal("16.00"), captor.getValue().getAmount());
        then(paymentEventPortOut).should().publishPaymentCreated(captor.getValue());
    }

    @Test
    void shouldIgnoreDuplicatedTicketEvent() {
        UUID ticketId = UUID.randomUUID();
        given(paymentPortOut.existsByReference(PaymentReferenceType.TICKET, ticketId)).willReturn(true);

        service.createTicketCharge(ticketId, "ABC1234", new BigDecimal("16.00"));

        then(paymentPortOut).should(never()).save(any());
        then(paymentEventPortOut).shouldHaveNoInteractions();
    }

    @Test
    void shouldConfirmPendingPayment() {
        var payment = new Payment(PaymentReferenceType.TICKET, UUID.randomUUID(), null, "teste", new BigDecimal("10.00"));
        given(paymentPortOut.findById(payment.getId())).willReturn(Optional.of(payment));

        service.confirmPayment(payment.getId(), PaymentMethod.PIX);

        assertEquals(PaymentStatus.PAID, payment.getStatus());
        assertEquals(PaymentMethod.PIX, payment.getMethod());
        assertNotNull(payment.getPaidAt());
        then(paymentEventPortOut).should().publishPaymentConfirmed(payment);
    }

    @Test
    void shouldNotConfirmCanceledPayment() {
        var payment = new Payment(PaymentReferenceType.TICKET, UUID.randomUUID(), null, "teste", new BigDecimal("10.00"));
        payment.cancel();
        given(paymentPortOut.findById(payment.getId())).willReturn(Optional.of(payment));

        assertThrows(BusinessException.class, () -> service.confirmPayment(payment.getId(), PaymentMethod.PIX));
        then(paymentEventPortOut).shouldHaveNoInteractions();
    }

    @Test
    void shouldCancelPendingChargesOfCanceledSubscription() {
        UUID subscriptionId = UUID.randomUUID();
        var payment = new Payment(PaymentReferenceType.SUBSCRIPTION, subscriptionId, UUID.randomUUID(), "teste", new BigDecimal("350.00"));
        given(paymentPortOut.findByReferenceAndStatus(PaymentReferenceType.SUBSCRIPTION, subscriptionId, PaymentStatus.PENDING))
                .willReturn(List.of(payment));

        service.cancelPendingCharges(PaymentReferenceType.SUBSCRIPTION, subscriptionId);

        assertEquals(PaymentStatus.CANCELED, payment.getStatus());
        then(paymentPortOut).should().save(payment);
    }

    @Test
    void shouldRejectChargeWithoutAmount() {
        assertThrows(BusinessException.class,
                () -> new Payment(PaymentReferenceType.TICKET, UUID.randomUUID(), null, "teste", BigDecimal.ZERO));
    }
}
