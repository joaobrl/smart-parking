package br.com.smart_parking.subscription.core.mapper;

import br.com.smart_parking.subscription.core.domain.Plan;
import br.com.smart_parking.subscription.core.domain.Subscription;
import br.com.smart_parking.subscription.core.port.out.dto.PlanResponseDto;
import br.com.smart_parking.subscription.core.port.out.dto.SubscriptionResponseDto;
import br.com.smart_parking.subscription.core.port.out.dto.SubscriptionVerificationResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SubscriptionWebMapper {

    PlanResponseDto toResponse(Plan plan);

    SubscriptionResponseDto toResponse(Subscription subscription);

    @Mapping(source = "id", target = "subscriptionId")
    SubscriptionVerificationResponseDto toVerification(Subscription subscription);
}
