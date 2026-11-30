package br.com.smart_parking.subscription.core.domain;

import br.com.smart_parking.subscription.core.domain.enums.SubscriptionStatus;
import br.com.smart_parking.subscription.core.domain.enums.VehicleCategory;
import br.com.smart_parking.subscription.core.domain.exception.BusinessException;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;

@EqualsAndHashCode(of = "id")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Subscription {

    public static final int MAX_LICENSE_PLATES = 2;

    private UUID id;
    private UUID customerId;
    private UUID planId;
    private VehicleCategory category;
    private boolean electric;
    private BigDecimal monthlyPrice;
    private List<String> licensePlates;
    private SubscriptionStatus status;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDateTime createdAt;
    private LocalDateTime canceledAt;

    public static Subscription create(UUID customerId, Plan plan, List<String> licensePlates, LocalDate startDate) {
        if (!plan.isActive()) {
            throw new BusinessException("O plano " + plan.getName() + " não está disponível para novas assinaturas.");
        }
        if (licensePlates == null || licensePlates.isEmpty()) {
            throw new BusinessException("Informe ao menos uma placa para a assinatura.");
        }
        List<String> plates = List.copyOf(new LinkedHashSet<>(licensePlates.stream().map(LicensePlate::normalize).toList()));
        if (plates.size() > MAX_LICENSE_PLATES) {
            throw new BusinessException("A assinatura permite no máximo " + MAX_LICENSE_PLATES + " placas.");
        }

        var subscription = new Subscription();
        subscription.id = UUID.randomUUID();
        subscription.customerId = customerId;
        subscription.planId = plan.getId();
        subscription.category = plan.getCategory();
        subscription.electric = plan.isElectric();
        subscription.monthlyPrice = plan.getMonthlyPrice();
        subscription.licensePlates = plates;
        subscription.status = SubscriptionStatus.ACTIVE;
        subscription.startDate = startDate;
        subscription.endDate = startDate.plusMonths(1);
        subscription.createdAt = LocalDateTime.now();
        return subscription;
    }

    public void cancel() {
        if (status == SubscriptionStatus.CANCELED || status == SubscriptionStatus.EXPIRED) {
            throw new BusinessException("A assinatura já está " + status.getLabel().toLowerCase() + ".");
        }
        this.status = SubscriptionStatus.CANCELED;
        this.canceledAt = LocalDateTime.now();
    }

    public boolean expireIfDue(LocalDate today) {
        if (status == SubscriptionStatus.ACTIVE && endDate.isBefore(today)) {
            this.status = SubscriptionStatus.EXPIRED;
            return true;
        }
        return false;
    }
}
