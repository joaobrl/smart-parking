package br.com.smart_parking.access.core.port.out;

import br.com.smart_parking.access.core.domain.Ticket;
import br.com.smart_parking.access.core.domain.TicketFilter;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TicketPortOut {

    void save(Ticket ticket);

    Optional<Ticket> findById(UUID id);

    boolean existsOpenTicketForAnyPlate(Collection<String> licensePlates);

    List<Ticket> findAll(TicketFilter filter);
}
