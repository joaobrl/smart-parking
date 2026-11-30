package br.com.smart_parking.notification.core.port.out;

import br.com.smart_parking.notification.core.domain.Notification;

public interface NotificationSenderPortOut {

    void send(Notification notification);
}
