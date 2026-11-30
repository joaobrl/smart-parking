package br.com.smart_parking.parking.api.kafka.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record TicketClosedEvent(
        UUID ticketId,
        UUID parkingId,
        UUID spaceId
) {
}
