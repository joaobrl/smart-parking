package br.com.smart_parking.notification.core.application.service;

import br.com.smart_parking.notification.core.domain.Notification;
import br.com.smart_parking.notification.core.port.in.NotificationPortIn;
import br.com.smart_parking.notification.core.port.out.NotificationSenderPortOut;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationService implements NotificationPortIn {

    private static final Locale PT_BR = Locale.of("pt", "BR");
    private static final DateTimeFormatter DATE_TIME = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final NotificationSenderPortOut sender;

    @Override
    public void notifyCustomerCreated(String name, String email) {
        sender.send(new Notification(email, "Bem-vindo ao Smart Parking",
                "Olá, " + name + "! Seu cadastro no Smart Parking foi realizado com sucesso."));
    }

    @Override
    public void notifyTicketOpened(String licensePlate, String spaceCode, LocalDateTime entryTime) {
        sender.send(new Notification(licensePlate, "Entrada registrada",
                "Entrada do veículo " + licensePlate + " registrada em " + entryTime.format(DATE_TIME)
                        + ". Vaga: " + spaceCode + "."));
    }

    @Override
    public void notifyTicketClosed(String licensePlate, BigDecimal amount, String paymentModel) {
        String detail = "ASSINATURA".equals(paymentModel)
                ? "Saída coberta pela sua assinatura."
                : "Valor a pagar: " + currency(amount) + ".";
        sender.send(new Notification(licensePlate, "Saída registrada",
                "Saída do veículo " + licensePlate + " registrada. " + detail));
    }

    @Override
    public void notifySubscriptionCreated(UUID customerId, List<String> licensePlates, LocalDate endDate) {
        sender.send(new Notification(customerId.toString(), "Assinatura ativada",
                "Sua assinatura para as placas " + String.join(", ", licensePlates)
                        + " está ativa até " + endDate.format(DATE) + "."));
    }

    @Override
    public void notifySubscriptionCanceled(UUID customerId, UUID subscriptionId) {
        sender.send(new Notification(customerId.toString(), "Assinatura cancelada",
                "Sua assinatura " + subscriptionId + " foi cancelada."));
    }

    @Override
    public void notifyPaymentCreated(String recipient, String description, BigDecimal amount) {
        sender.send(new Notification(recipient, "Nova cobrança",
                "Cobrança gerada: " + description + ". Valor: " + currency(amount) + "."));
    }

    @Override
    public void notifyPaymentConfirmed(String recipient, String description, BigDecimal amount, String method) {
        sender.send(new Notification(recipient, "Pagamento confirmado",
                "Pagamento de " + currency(amount) + " via " + method + " confirmado (" + description + ")."));
    }

    private String currency(BigDecimal amount) {
        return NumberFormat.getCurrencyInstance(PT_BR).format(amount);
    }
}
