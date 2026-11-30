package br.com.smart_parking.access.core.domain;

import br.com.smart_parking.access.core.domain.enums.PaymentModel;
import br.com.smart_parking.access.core.domain.enums.PreferentialType;
import br.com.smart_parking.access.core.domain.enums.TicketStatus;
import br.com.smart_parking.access.core.domain.enums.VehicleCategory;
import br.com.smart_parking.access.core.domain.exception.BusinessException;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@EqualsAndHashCode(of = "id")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Ticket {

    public static final String SUBSCRIPTION_RULE = "ASSINATURA";

    private UUID id;
    private UUID parkingId;
    private UUID spaceId;
    private String spaceCode;
    private boolean electricSpace;
    private String licensePlate;
    private VehicleCategory category;
    private boolean electric;
    private PreferentialType preferentialType;
    private TicketStatus status;
    private PaymentModel paymentModel;
    private UUID subscriptionId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private BigDecimal price;
    private String pricingRule;

    public static Ticket open(UUID parkingId, AllocatedSpace space, String licensePlate, VehicleCategory category,
                              boolean electric, PreferentialType preferentialType, UUID subscriptionId) {
        var ticket = new Ticket();
        ticket.id = UUID.randomUUID();
        ticket.parkingId = parkingId;
        ticket.spaceId = space.id();
        ticket.spaceCode = space.code();
        ticket.electricSpace = space.electric();
        ticket.licensePlate = licensePlate;
        ticket.category = category;
        ticket.electric = electric;
        ticket.preferentialType = preferentialType == null ? PreferentialType.NONE : preferentialType;
        ticket.status = TicketStatus.OPEN;
        ticket.subscriptionId = subscriptionId;
        ticket.paymentModel = subscriptionId == null ? PaymentModel.PAY_PER_USE : PaymentModel.SUBSCRIPTION;
        ticket.entryTime = LocalDateTime.now();
        return ticket;
    }

    public void close(LocalDateTime exitTime, PriceQuote quote) {
        if (status == TicketStatus.CLOSED) {
            throw new BusinessException("Ticket com id " + id + " já foi finalizado.");
        }
        this.exitTime = exitTime;
        this.price = quote.amount();
        this.pricingRule = quote.rule();
        this.status = TicketStatus.CLOSED;
    }

    public boolean isSubscription() {
        return paymentModel == PaymentModel.SUBSCRIPTION;
    }

    public boolean isClosed() {
        return status == TicketStatus.CLOSED;
    }
}
