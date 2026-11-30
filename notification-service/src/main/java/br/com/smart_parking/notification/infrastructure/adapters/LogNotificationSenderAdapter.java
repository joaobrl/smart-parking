package br.com.smart_parking.notification.infrastructure.adapters;

import br.com.smart_parking.notification.core.domain.Notification;
import br.com.smart_parking.notification.core.port.out.NotificationSenderPortOut;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Temporary sender that only logs. To be replaced by e-mail/SMS/push providers.
 */
@Slf4j
@Component
public class LogNotificationSenderAdapter implements NotificationSenderPortOut {

    @Override
    public void send(Notification notification) {
        log.info("Notificação enviada: destinatario={}, assunto={}, mensagem={}",
                notification.recipient(), notification.subject(), notification.message());
    }
}
