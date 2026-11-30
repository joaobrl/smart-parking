package br.com.smart_parking.access.core.port.out;

import br.com.smart_parking.access.core.domain.SubscriptionInfo;

import java.util.Optional;

public interface SubscriptionClientPortOut {

    Optional<SubscriptionInfo> findActiveSubscription(String licensePlate);
}
