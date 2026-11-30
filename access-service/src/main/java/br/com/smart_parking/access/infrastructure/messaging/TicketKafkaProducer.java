package br.com.smart_parking.access.infrastructure.messaging;

import br.com.smart_parking.access.core.domain.Ticket;
import br.com.smart_parking.access.core.port.out.TicketEventPortOut;
import br.com.smart_parking.access.infrastructure.messaging.event.TicketClosedEvent;
import br.com.smart_parking.access.infrastructure.messaging.event.TicketOpenedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class TicketKafkaProducer implements TicketEventPortOut {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final JsonMapper jsonMapper;

    @Value("${smart-parking.kafka.topics.ticket-opened}")
    private String ticketOpenedTopic;

    @Value("${smart-parking.kafka.topics.ticket-closed}")
    private String ticketClosedTopic;

    @Override
    public void publishTicketOpened(Ticket ticket) {
        var event = new TicketOpenedEvent(ticket.getId(), ticket.getParkingId(), ticket.getSpaceId(), ticket.getSpaceCode(),
                ticket.getLicensePlate(), ticket.getCategory().getLabel(), ticket.getPaymentModel().getLabel(),
                ticket.getSubscriptionId(), ticket.getEntryTime());
        send(ticketOpenedTopic, ticket, event);
    }

    @Override
    public void publishTicketClosed(Ticket ticket) {
        var event = new TicketClosedEvent(ticket.getId(), ticket.getParkingId(), ticket.getSpaceId(), ticket.getLicensePlate(),
                ticket.getCategory().getLabel(), ticket.getPaymentModel().getLabel(), ticket.getSubscriptionId(),
                ticket.getEntryTime(), ticket.getExitTime(), ticket.getPrice(), ticket.getPricingRule());
        send(ticketClosedTopic, ticket, event);
    }

    private void send(String topic, Ticket ticket, Object event) {
        String payload = jsonMapper.writeValueAsString(event);
        kafkaTemplate.send(topic, ticket.getId().toString(), payload)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Falha ao publicar evento no tópico {} para o ticket {}: {}", topic, ticket.getId(), ex.getMessage());
                    } else {
                        log.info("Evento publicado no tópico {} para o ticket {}", topic, ticket.getId());
                    }
                });
    }
}
