package br.com.smart_parking.payment.api.kafka;

import br.com.smart_parking.payment.api.kafka.event.SubscriptionEvent;
import br.com.smart_parking.payment.api.kafka.event.TicketClosedEvent;
import br.com.smart_parking.payment.core.domain.enums.PaymentReferenceType;
import br.com.smart_parking.payment.core.port.in.PaymentPortIn;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentEventsConsumer {

    private final PaymentPortIn paymentPortIn;
    private final JsonMapper jsonMapper;

    @KafkaListener(topics = "${smart-parking.kafka.topics.ticket-closed}")
    public void onTicketClosed(String message) {
        var event = jsonMapper.readValue(message, TicketClosedEvent.class);
        if (!event.isChargeable()) {
            log.info("Ticket {} não gera cobrança (modalidade={}, valor={}).", event.ticketId(), event.paymentModel(), event.amount());
            return;
        }
        paymentPortIn.createTicketCharge(event.ticketId(), event.licensePlate(), event.amount());
    }

    @KafkaListener(topics = "${smart-parking.kafka.topics.subscription-created}")
    public void onSubscriptionCreated(String message) {
        var event = jsonMapper.readValue(message, SubscriptionEvent.class);
        paymentPortIn.createSubscriptionCharge(event.subscriptionId(), event.customerId(), event.monthlyPrice());
    }

    @KafkaListener(topics = "${smart-parking.kafka.topics.subscription-canceled}")
    public void onSubscriptionCanceled(String message) {
        var event = jsonMapper.readValue(message, SubscriptionEvent.class);
        paymentPortIn.cancelPendingCharges(PaymentReferenceType.SUBSCRIPTION, event.subscriptionId());
    }
}
