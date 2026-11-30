package br.com.smart_parking.subscription.infrastructure.persistence.postgresql.entity;

import br.com.smart_parking.subscription.core.domain.enums.VehicleCategory;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "plan")
@Getter
@Setter
public class PlanEntity {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleCategory category;

    private boolean electric;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal monthlyPrice;

    private boolean active;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}
