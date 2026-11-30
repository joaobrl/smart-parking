package br.com.smart_parking.parking.api.kafka;

import br.com.smart_parking.parking.api.kafka.event.TicketClosedEvent;
import br.com.smart_parking.parking.core.domain.exception.BusinessException;
import br.com.smart_parking.parking.core.domain.exception.NotFoundException;
import br.com.smart_parking.parking.core.port.in.SpacePortIn;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class TicketClosedConsumer {

    private final SpacePortIn spacePortIn;
    private final JsonMapper jsonMapper;

    @KafkaListener(topics = "${smart-parking.kafka.topics.ticket-closed}")
    public void consume(String message) {
        var event = jsonMapper.readValue(message, TicketClosedEvent.class);
        log.info("Evento de ticket fechado recebido: ticket={}, vaga={}", event.ticketId(), event.spaceId());
        try {
            spacePortIn.releaseSpace(event.spaceId());
        } catch (BusinessException | NotFoundException ex) {
            log.warn("Vaga {} não foi liberada: {}", event.spaceId(), ex.getMessage());
        }
    }
}
