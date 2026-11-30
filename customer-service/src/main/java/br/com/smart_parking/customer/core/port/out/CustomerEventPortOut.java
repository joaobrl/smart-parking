package br.com.smart_parking.customer.core.port.out;

import br.com.smart_parking.customer.core.domain.Customer;

public interface CustomerEventPortOut {

    void publishCustomerCreated(Customer customer);
}
