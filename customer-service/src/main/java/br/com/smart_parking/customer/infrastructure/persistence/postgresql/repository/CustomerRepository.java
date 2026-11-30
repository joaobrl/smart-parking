package br.com.smart_parking.customer.infrastructure.persistence.postgresql.repository;

import br.com.smart_parking.customer.infrastructure.persistence.postgresql.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<CustomerEntity, UUID> {

    boolean existsByCpf(String cpf);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, UUID id);
}
