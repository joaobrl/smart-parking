package br.com.smart_parking.access.core.mapper;

import br.com.smart_parking.access.core.domain.Ticket;
import br.com.smart_parking.access.core.port.out.dto.TicketResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TicketWebMapper {

    TicketResponseDto toResponse(Ticket ticket);
}
