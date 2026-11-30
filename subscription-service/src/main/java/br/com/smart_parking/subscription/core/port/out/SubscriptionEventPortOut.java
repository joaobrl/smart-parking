package br.com.smart_parking.subscription.core.port.out;

import br.com.smart_parking.subscription.core.domain.Subscription;

public interface SubscriptionEventPortOut {

    void publishSubscriptionCreated(Subscription subscription);

    void publishSubscriptionCanceled(Subscription subscription);
}
