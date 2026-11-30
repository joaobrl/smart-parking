package br.com.smart_parking.access.infrastructure.persistence.postgresql.entity;

import br.com.smart_parking.access.core.domain.enums.PaymentModel;
import br.com.smart_parking.access.core.domain.enums.PreferentialType;
import br.com.smart_parking.access.core.domain.enums.TicketStatus;
import br.com.smart_parking.access.core.domain.enums.VehicleCategory;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "ticket", indexes = @Index(name = "idx_ticket_plate_status", columnList = "licensePlate, status"))
@Getter
@Setter
public class TicketEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID parkingId;

    @Column(nullable = false)
    private UUID spaceId;

    private String spaceCode;

    private boolean electricSpace;

    @Column(nullable = false, length = 7)
    private String licensePlate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleCategory category;

    private boolean electric;

    @Enumerated(EnumType.STRING)
    private PreferentialType preferentialType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TicketStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentModel paymentModel;

    private UUID subscriptionId;

    @Column(nullable = false)
    private LocalDateTime entryTime;

    private LocalDateTime exitTime;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    private String pricingRule;
}
