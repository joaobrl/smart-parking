package br.com.smart_parking.access.api.rest;

import br.com.smart_parking.access.core.port.in.dto.TicketRequestDto;
import br.com.smart_parking.access.core.port.out.dto.TicketResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@RequestMapping("/smart-parking/tickets")
public interface TicketController {

    @PostMapping
    ResponseEntity<TicketResponseDto> openTicket(@Valid @RequestBody TicketRequestDto request, UriComponentsBuilder uri);

    @GetMapping
    ResponseEntity<List<TicketResponseDto>> listTickets(@RequestParam(name = "status", required = false) String status,
                                                        @RequestParam(name = "categoria", required = false) String category,
                                                        @RequestParam(name = "estacionamento_id", required = false) UUID parkingId,
                                                        @RequestParam(name = "placa", required = false) String licensePlate);

    @GetMapping("/{id}")
    ResponseEntity<TicketResponseDto> findTicket(@PathVariable UUID id);

    @PatchMapping("/{id}/saida")
    ResponseEntity<TicketResponseDto> closeTicket(@PathVariable UUID id);
}
