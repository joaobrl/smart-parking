package br.com.smart_parking.access.infrastructure.adapters;

import br.com.smart_parking.access.core.domain.Ticket;
import br.com.smart_parking.access.core.domain.TicketFilter;
import br.com.smart_parking.access.core.domain.enums.TicketStatus;
import br.com.smart_parking.access.core.port.out.TicketPortOut;
import br.com.smart_parking.access.infrastructure.mapper.TicketPersistenceMapper;
import br.com.smart_parking.access.infrastructure.persistence.postgresql.repository.TicketRepository;
import br.com.smart_parking.access.infrastructure.persistence.postgresql.repository.TicketSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class TicketAdapter implements TicketPortOut {

    private final TicketRepository repository;
    private final TicketPersistenceMapper mapper;

    @Override
    public void save(Ticket ticket) {
        repository.save(mapper.toEntity(ticket));
    }

    @Override
    public Optional<Ticket> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public boolean existsOpenTicketForAnyPlate(Collection<String> licensePlates) {
        return repository.existsByLicensePlateInAndStatus(licensePlates, TicketStatus.OPEN);
    }

    @Override
    public List<Ticket> findAll(TicketFilter filter) {
        return repository.findAll(TicketSpecifications.fromFilter(filter), Sort.by(Sort.Direction.DESC, "entryTime"))
                .stream().map(mapper::toDomain).toList();
    }
}
