package br.com.smart_parking.notification.core.application.service;

import br.com.smart_parking.notification.core.domain.Notification;
import br.com.smart_parking.notification.core.port.out.NotificationSenderPortOut;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationSenderPortOut sender;

    @InjectMocks
    private NotificationService service;

    @Test
    void shouldInformAmountForPayPerUseExit() {
        service.notifyTicketClosed("ABC1234", new BigDecimal("16.00"), "AVULSO");

        var captor = ArgumentCaptor.forClass(Notification.class);
        then(sender).should().send(captor.capture());
        assertEquals("Saída do veículo ABC1234 registrada. Valor a pagar: R$ 16,00.", captor.getValue().message());
    }

    @Test
    void shouldInformSubscriptionCoverageForSubscriberExit() {
        service.notifyTicketClosed("ABC1234", BigDecimal.ZERO, "ASSINATURA");

        var captor = ArgumentCaptor.forClass(Notification.class);
        then(sender).should().send(captor.capture());
        assertEquals("Saída do veículo ABC1234 registrada. Saída coberta pela sua assinatura.", captor.getValue().message());
    }
}
