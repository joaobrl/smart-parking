package br.com.smart_parking.access.api.rest;

import br.com.smart_parking.access.core.domain.TicketFilter;
import br.com.smart_parking.access.core.domain.enums.TicketStatus;
import br.com.smart_parking.access.core.domain.enums.VehicleCategory;
import br.com.smart_parking.access.core.port.in.TicketPortIn;
import br.com.smart_parking.access.core.port.in.dto.TicketRequestDto;
import br.com.smart_parking.access.core.port.out.dto.TicketResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class TicketControllerImpl implements TicketController {

    private final TicketPortIn ticketPortIn;

    @Override
    public ResponseEntity<TicketResponseDto> openTicket(TicketRequestDto request, UriComponentsBuilder uriBuilder) {
        var ticket = ticketPortIn.openTicket(request);
        var uri = uriBuilder.path("/smart-parking/tickets/{id}").buildAndExpand(ticket.id()).toUri();
        return ResponseEntity.created(uri).body(ticket);
    }

    @Override
    public ResponseEntity<List<TicketResponseDto>> listTickets(String status, String category, UUID parkingId, String licensePlate) {
        var filter = new TicketFilter(
                status == null ? null : TicketStatus.fromLabel(status),
                category == null ? null : VehicleCategory.fromLabel(category),
                parkingId,
                licensePlate
        );
        return ResponseEntity.ok(ticketPortIn.listTickets(filter));
    }

    @Override
    public ResponseEntity<TicketResponseDto> findTicket(UUID id) {
        return ResponseEntity.ok(ticketPortIn.findTicket(id));
    }

    @Override
    public ResponseEntity<TicketResponseDto> closeTicket(UUID id) {
        return ResponseEntity.ok(ticketPortIn.closeTicket(id));
    }
}
