package br.com.smart_parking.payment.core.port.out;

import br.com.smart_parking.payment.core.domain.Payment;

public interface PaymentEventPortOut {

    void publishPaymentCreated(Payment payment);

    void publishPaymentConfirmed(Payment payment);
}
