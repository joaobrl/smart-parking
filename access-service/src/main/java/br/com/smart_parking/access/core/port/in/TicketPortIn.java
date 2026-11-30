package br.com.smart_parking.access.core.port.in;

import br.com.smart_parking.access.core.domain.TicketFilter;
import br.com.smart_parking.access.core.port.in.dto.TicketRequestDto;
import br.com.smart_parking.access.core.port.out.dto.TicketResponseDto;

import java.util.List;
import java.util.UUID;

public interface TicketPortIn {

    TicketResponseDto openTicket(TicketRequestDto request);

    List<TicketResponseDto> listTickets(TicketFilter filter);

    TicketResponseDto findTicket(UUID id);

    TicketResponseDto closeTicket(UUID id);
}
