package br.com.smart_parking.subscription.core.domain;

import br.com.smart_parking.subscription.core.domain.enums.VehicleCategory;
import br.com.smart_parking.subscription.core.domain.exception.BusinessException;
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
public class Plan {

    private UUID id;
    private String name;
    private VehicleCategory category;
    private boolean electric;
    private BigDecimal monthlyPrice;
    private boolean active;
    private LocalDateTime createdAt;

    public Plan(String name, VehicleCategory category, boolean electric, BigDecimal monthlyPrice) {
        if (monthlyPrice == null || monthlyPrice.signum() <= 0) {
            throw new BusinessException("O valor mensal do plano deve ser maior que zero.");
        }
        this.id = UUID.randomUUID();
        this.name = name;
        this.category = category;
        this.electric = electric;
        this.monthlyPrice = monthlyPrice;
        this.active = true;
        this.createdAt = LocalDateTime.now();
    }

    public void deactivate() {
        if (!active) {
            throw new BusinessException("O plano " + name + " já está desativado.");
        }
        this.active = false;
    }
}
