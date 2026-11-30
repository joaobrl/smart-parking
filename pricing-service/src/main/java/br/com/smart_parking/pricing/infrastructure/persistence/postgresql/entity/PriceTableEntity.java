package br.com.smart_parking.pricing.infrastructure.persistence.postgresql.entity;

import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "price_table", uniqueConstraints = @UniqueConstraint(columnNames = {"category", "electric"}))
@Getter
@Setter
public class PriceTableEntity {

    @Id
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleCategory category;

    @Column(nullable = false)
    private boolean electric;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal fractionPrice;

    @Column(nullable = false)
    private int fractionMinutes;

    @Column(nullable = false)
    private int toleranceMinutes;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal dailyCap;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal overnightPrice;

    @Column(nullable = false)
    private LocalTime overnightStart;

    @Column(nullable = false)
    private LocalTime overnightEnd;

    private LocalDateTime updatedAt;
}
