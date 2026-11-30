package br.com.smart_parking.notification.core.port.in;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface NotificationPortIn {

    void notifyCustomerCreated(String name, String email);

    void notifyTicketOpened(String licensePlate, String spaceCode, LocalDateTime entryTime);

    void notifyTicketClosed(String licensePlate, BigDecimal amount, String paymentModel);

    void notifySubscriptionCreated(UUID customerId, List<String> licensePlates, LocalDate endDate);

    void notifySubscriptionCanceled(UUID customerId, UUID subscriptionId);

    void notifyPaymentCreated(String recipient, String description, BigDecimal amount);

    void notifyPaymentConfirmed(String recipient, String description, BigDecimal amount, String method);
}
