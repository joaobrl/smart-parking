package br.com.smart_parking.subscription.api.rest;

import br.com.smart_parking.subscription.core.domain.enums.SubscriptionStatus;
import br.com.smart_parking.subscription.core.port.in.SubscriptionPortIn;
import br.com.smart_parking.subscription.core.port.in.dto.SubscriptionRequestDto;
import br.com.smart_parking.subscription.core.port.out.dto.SubscriptionResponseDto;
import br.com.smart_parking.subscription.core.port.out.dto.SubscriptionVerificationResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class SubscriptionControllerImpl implements SubscriptionController {

    private final SubscriptionPortIn subscriptionPortIn;

    @Override
    public ResponseEntity<SubscriptionResponseDto> createSubscription(SubscriptionRequestDto request, UriComponentsBuilder uriBuilder) {
        var subscription = subscriptionPortIn.createSubscription(request);
        var uri = uriBuilder.path("/smart-parking/assinaturas/{id}").buildAndExpand(subscription.id()).toUri();
        return ResponseEntity.created(uri).body(subscription);
    }

    @Override
    public ResponseEntity<List<SubscriptionResponseDto>> listSubscriptions(UUID customerId, String status) {
        var subscriptionStatus = status == null ? null : SubscriptionStatus.fromLabel(status);
        return ResponseEntity.ok(subscriptionPortIn.listSubscriptions(customerId, subscriptionStatus));
    }

    @Override
    public ResponseEntity<SubscriptionResponseDto> findSubscription(UUID id) {
        return ResponseEntity.ok(subscriptionPortIn.findSubscription(id));
    }

    @Override
    public ResponseEntity<SubscriptionResponseDto> cancelSubscription(UUID id) {
        return ResponseEntity.ok(subscriptionPortIn.cancelSubscription(id));
    }

    @Override
    public ResponseEntity<SubscriptionVerificationResponseDto> verifyLicensePlate(String licensePlate) {
        return ResponseEntity.ok(subscriptionPortIn.verifyLicensePlate(licensePlate));
    }
}
