package br.com.smart_parking.payment.infrastructure.messaging;

import br.com.smart_parking.payment.core.domain.Payment;
import br.com.smart_parking.payment.core.port.out.PaymentEventPortOut;
import br.com.smart_parking.payment.infrastructure.messaging.event.PaymentEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentKafkaProducer implements PaymentEventPortOut {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final JsonMapper jsonMapper;

    @Value("${smart-parking.kafka.topics.payment-created}")
    private String paymentCreatedTopic;

    @Value("${smart-parking.kafka.topics.payment-confirmed}")
    private String paymentConfirmedTopic;

    @Override
    public void publishPaymentCreated(Payment payment) {
        send(paymentCreatedTopic, payment);
    }

    @Override
    public void publishPaymentConfirmed(Payment payment) {
        send(paymentConfirmedTopic, payment);
    }

    private void send(String topic, Payment payment) {
        var event = new PaymentEvent(payment.getId(), payment.getReferenceType().getLabel(), payment.getReferenceId(),
                payment.getCustomerId(), payment.getDescription(), payment.getAmount(), payment.getStatus().getLabel(),
                payment.getMethod() == null ? null : payment.getMethod().getLabel(), payment.getPaidAt());
        kafkaTemplate.send(topic, payment.getId().toString(), jsonMapper.writeValueAsString(event))
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Falha ao publicar evento no tópico {} para o pagamento {}: {}", topic, payment.getId(), ex.getMessage());
                    }
                });
    }
}
