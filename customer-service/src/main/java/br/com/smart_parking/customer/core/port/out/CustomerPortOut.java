package br.com.smart_parking.customer.core.port.out;

import br.com.smart_parking.customer.core.domain.Customer;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CustomerPortOut {

    void save(Customer customer);

    Optional<Customer> findById(UUID id);

    List<Customer> findAll();

    boolean existsByCpf(String cpf);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, UUID id);
}
