package br.com.smart_parking.notification.api.kafka;

import br.com.smart_parking.notification.core.port.in.NotificationPortIn;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationEventsConsumer {

    private final NotificationPortIn notificationPortIn;
    private final JsonMapper jsonMapper;

    @KafkaListener(topics = "${smart-parking.kafka.topics.customer-created}")
    public void onCustomerCreated(String message) {
        JsonNode event = jsonMapper.readTree(message);
        notificationPortIn.notifyCustomerCreated(text(event, "name"), text(event, "email"));
    }

    @KafkaListener(topics = "${smart-parking.kafka.topics.ticket-opened}")
    public void onTicketOpened(String message) {
        JsonNode event = jsonMapper.readTree(message);
        notificationPortIn.notifyTicketOpened(text(event, "licensePlate"), text(event, "spaceCode"),
                LocalDateTime.parse(text(event, "entryTime")));
    }

    @KafkaListener(topics = "${smart-parking.kafka.topics.ticket-closed}")
    public void onTicketClosed(String message) {
        JsonNode event = jsonMapper.readTree(message);
        notificationPortIn.notifyTicketClosed(text(event, "licensePlate"), decimal(event, "amount"), text(event, "paymentModel"));
    }

    @KafkaListener(topics = "${smart-parking.kafka.topics.subscription-created}")
    public void onSubscriptionCreated(String message) {
        JsonNode event = jsonMapper.readTree(message);
        List<String> plates = new ArrayList<>();
        event.get("licensePlates").forEach(plate -> plates.add(plate.asString()));
        notificationPortIn.notifySubscriptionCreated(UUID.fromString(text(event, "customerId")), plates,
                LocalDate.parse(text(event, "endDate")));
    }

    @KafkaListener(topics = "${smart-parking.kafka.topics.subscription-canceled}")
    public void onSubscriptionCanceled(String message) {
        JsonNode event = jsonMapper.readTree(message);
        notificationPortIn.notifySubscriptionCanceled(UUID.fromString(text(event, "customerId")),
                UUID.fromString(text(event, "subscriptionId")));
    }

    @KafkaListener(topics = "${smart-parking.kafka.topics.payment-created}")
    public void onPaymentCreated(String message) {
        JsonNode event = jsonMapper.readTree(message);
        notificationPortIn.notifyPaymentCreated(recipient(event), text(event, "description"), decimal(event, "amount"));
    }

    @KafkaListener(topics = "${smart-parking.kafka.topics.payment-confirmed}")
    public void onPaymentConfirmed(String message) {
        JsonNode event = jsonMapper.readTree(message);
        notificationPortIn.notifyPaymentConfirmed(recipient(event), text(event, "description"), decimal(event, "amount"),
                text(event, "method"));
    }

    private String recipient(JsonNode event) {
        String customerId = text(event, "customerId");
        return customerId != null ? customerId : text(event, "referenceId");
    }

    private String text(JsonNode event, String field) {
        JsonNode node = event.get(field);
        return node == null || node.isNull() ? null : node.asString();
    }

    private BigDecimal decimal(JsonNode event, String field) {
        JsonNode node = event.get(field);
        return node == null || node.isNull() ? BigDecimal.ZERO : node.decimalValue();
    }
}
