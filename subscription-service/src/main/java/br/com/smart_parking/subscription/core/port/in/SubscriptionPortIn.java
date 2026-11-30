package br.com.smart_parking.subscription.core.port.in;

import br.com.smart_parking.subscription.core.domain.enums.SubscriptionStatus;
import br.com.smart_parking.subscription.core.port.in.dto.SubscriptionRequestDto;
import br.com.smart_parking.subscription.core.port.out.dto.SubscriptionResponseDto;
import br.com.smart_parking.subscription.core.port.out.dto.SubscriptionVerificationResponseDto;

import java.util.List;
import java.util.UUID;

public interface SubscriptionPortIn {

    SubscriptionResponseDto createSubscription(SubscriptionRequestDto request);

    List<SubscriptionResponseDto> listSubscriptions(UUID customerId, SubscriptionStatus status);

    SubscriptionResponseDto findSubscription(UUID id);

    SubscriptionResponseDto cancelSubscription(UUID id);

    SubscriptionVerificationResponseDto verifyLicensePlate(String licensePlate);

    void expireDueSubscriptions();
}
