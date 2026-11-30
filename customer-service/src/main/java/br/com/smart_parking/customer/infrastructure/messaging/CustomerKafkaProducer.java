package br.com.smart_parking.customer.infrastructure.messaging;

import br.com.smart_parking.customer.core.domain.Customer;
import br.com.smart_parking.customer.core.port.out.CustomerEventPortOut;
import br.com.smart_parking.customer.infrastructure.messaging.event.CustomerCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class CustomerKafkaProducer implements CustomerEventPortOut {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final JsonMapper jsonMapper;

    @Value("${smart-parking.kafka.topics.customer-created}")
    private String customerCreatedTopic;

    @Override
    public void publishCustomerCreated(Customer customer) {
        var event = new CustomerCreatedEvent(customer.getId(), customer.getName(), customer.getEmail(), customer.getPhone());
        kafkaTemplate.send(customerCreatedTopic, customer.getId().toString(), jsonMapper.writeValueAsString(event))
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Falha ao publicar evento de cliente cadastrado {}: {}", customer.getId(), ex.getMessage());
                    }
                });
    }
}
