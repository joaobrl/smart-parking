package br.com.smart_parking.subscription.infrastructure.mapper;

import br.com.smart_parking.subscription.core.domain.Plan;
import br.com.smart_parking.subscription.core.domain.Subscription;
import br.com.smart_parking.subscription.infrastructure.persistence.postgresql.entity.PlanEntity;
import br.com.smart_parking.subscription.infrastructure.persistence.postgresql.entity.SubscriptionEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SubscriptionPersistenceMapper {

    public PlanEntity toEntity(Plan plan) {
        var entity = new PlanEntity();
        entity.setId(plan.getId());
        entity.setName(plan.getName());
        entity.setCategory(plan.getCategory());
        entity.setElectric(plan.isElectric());
        entity.setMonthlyPrice(plan.getMonthlyPrice());
        entity.setActive(plan.isActive());
        entity.setCreatedAt(plan.getCreatedAt());
        return entity;
    }

    public Plan toDomain(PlanEntity entity) {
        return new Plan(entity.getId(), entity.getName(), entity.getCategory(), entity.isElectric(),
                entity.getMonthlyPrice(), entity.isActive(), entity.getCreatedAt());
    }

    public SubscriptionEntity toEntity(Subscription subscription) {
        var entity = new SubscriptionEntity();
        entity.setId(subscription.getId());
        entity.setCustomerId(subscription.getCustomerId());
        entity.setPlanId(subscription.getPlanId());
        entity.setCategory(subscription.getCategory());
        entity.setElectric(subscription.isElectric());
        entity.setMonthlyPrice(subscription.getMonthlyPrice());
        entity.setLicensePlates(new ArrayList<>(subscription.getLicensePlates()));
        entity.setStatus(subscription.getStatus());
        entity.setStartDate(subscription.getStartDate());
        entity.setEndDate(subscription.getEndDate());
        entity.setCreatedAt(subscription.getCreatedAt());
        entity.setCanceledAt(subscription.getCanceledAt());
        return entity;
    }

    public Subscription toDomain(SubscriptionEntity entity) {
        return new Subscription(
                entity.getId(),
                entity.getCustomerId(),
                entity.getPlanId(),
                entity.getCategory(),
                entity.isElectric(),
                entity.getMonthlyPrice(),
                List.copyOf(entity.getLicensePlates()),
                entity.getStatus(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getCreatedAt(),
                entity.getCanceledAt()
        );
    }
}
