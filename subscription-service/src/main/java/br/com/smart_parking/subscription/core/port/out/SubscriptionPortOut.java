package br.com.smart_parking.subscription.core.port.out;

import br.com.smart_parking.subscription.core.domain.Subscription;
import br.com.smart_parking.subscription.core.domain.enums.SubscriptionStatus;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SubscriptionPortOut {

    void save(Subscription subscription);

    Optional<Subscription> findById(UUID id);

    List<Subscription> findAll(UUID customerId, SubscriptionStatus status);

    Optional<Subscription> findByLicensePlateAndStatus(String licensePlate, SubscriptionStatus status);

    boolean existsByLicensePlateAndStatusIn(String licensePlate, Collection<SubscriptionStatus> statuses);

    List<Subscription> findActiveEndingBefore(LocalDate date);
}
