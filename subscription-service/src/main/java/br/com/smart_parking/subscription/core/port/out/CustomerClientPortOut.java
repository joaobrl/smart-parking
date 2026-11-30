package br.com.smart_parking.subscription.core.port.out;

import java.util.UUID;

public interface CustomerClientPortOut {

    boolean customerExists(UUID customerId);
}
