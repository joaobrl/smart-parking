package br.com.smart_parking.subscription.infrastructure.messaging;

import br.com.smart_parking.subscription.core.domain.Subscription;
import br.com.smart_parking.subscription.core.port.out.SubscriptionEventPortOut;
import br.com.smart_parking.subscription.infrastructure.messaging.event.SubscriptionEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class SubscriptionKafkaProducer implements SubscriptionEventPortOut {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final JsonMapper jsonMapper;

    @Value("${smart-parking.kafka.topics.subscription-created}")
    private String subscriptionCreatedTopic;

    @Value("${smart-parking.kafka.topics.subscription-canceled}")
    private String subscriptionCanceledTopic;

    @Override
    public void publishSubscriptionCreated(Subscription subscription) {
        send(subscriptionCreatedTopic, subscription);
    }

    @Override
    public void publishSubscriptionCanceled(Subscription subscription) {
        send(subscriptionCanceledTopic, subscription);
    }

    private void send(String topic, Subscription subscription) {
        var event = new SubscriptionEvent(subscription.getId(), subscription.getCustomerId(), subscription.getPlanId(),
                subscription.getCategory().getLabel(), subscription.isElectric(), subscription.getMonthlyPrice(),
                subscription.getLicensePlates(), subscription.getStatus().getLabel(),
                subscription.getStartDate(), subscription.getEndDate());
        kafkaTemplate.send(topic, subscription.getId().toString(), jsonMapper.writeValueAsString(event))
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Falha ao publicar evento no tópico {} para a assinatura {}: {}", topic, subscription.getId(), ex.getMessage());
                    } else {
                        log.info("Evento publicado no tópico {} para a assinatura {}", topic, subscription.getId());
                    }
                });
    }
}
