package br.com.smart_parking.notification.core.domain;

public record Notification(
        String recipient,
        String subject,
        String message
) {
}
