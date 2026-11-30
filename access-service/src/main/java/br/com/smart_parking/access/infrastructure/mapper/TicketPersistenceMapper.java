package br.com.smart_parking.access.infrastructure.mapper;

import br.com.smart_parking.access.core.domain.Ticket;
import br.com.smart_parking.access.infrastructure.persistence.postgresql.entity.TicketEntity;
import org.springframework.stereotype.Component;

@Component
public class TicketPersistenceMapper {

    public TicketEntity toEntity(Ticket ticket) {
        var entity = new TicketEntity();
        entity.setId(ticket.getId());
        entity.setParkingId(ticket.getParkingId());
        entity.setSpaceId(ticket.getSpaceId());
        entity.setSpaceCode(ticket.getSpaceCode());
        entity.setElectricSpace(ticket.isElectricSpace());
        entity.setLicensePlate(ticket.getLicensePlate());
        entity.setCategory(ticket.getCategory());
        entity.setElectric(ticket.isElectric());
        entity.setPreferentialType(ticket.getPreferentialType());
        entity.setStatus(ticket.getStatus());
        entity.setPaymentModel(ticket.getPaymentModel());
        entity.setSubscriptionId(ticket.getSubscriptionId());
        entity.setEntryTime(ticket.getEntryTime());
        entity.setExitTime(ticket.getExitTime());
        entity.setPrice(ticket.getPrice());
        entity.setPricingRule(ticket.getPricingRule());
        return entity;
    }

    public Ticket toDomain(TicketEntity entity) {
        return new Ticket(
                entity.getId(),
                entity.getParkingId(),
                entity.getSpaceId(),
                entity.getSpaceCode(),
                entity.isElectricSpace(),
                entity.getLicensePlate(),
                entity.getCategory(),
                entity.isElectric(),
                entity.getPreferentialType(),
                entity.getStatus(),
                entity.getPaymentModel(),
                entity.getSubscriptionId(),
                entity.getEntryTime(),
                entity.getExitTime(),
                entity.getPrice(),
                entity.getPricingRule()
        );
    }
}
