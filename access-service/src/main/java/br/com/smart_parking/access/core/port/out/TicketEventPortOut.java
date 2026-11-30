package br.com.smart_parking.access.core.port.out;

import br.com.smart_parking.access.core.domain.Ticket;

public interface TicketEventPortOut {

    void publishTicketOpened(Ticket ticket);

    void publishTicketClosed(Ticket ticket);
}
