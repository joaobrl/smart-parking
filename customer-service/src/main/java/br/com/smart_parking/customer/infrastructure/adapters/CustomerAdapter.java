package br.com.smart_parking.customer.infrastructure.adapters;

import br.com.smart_parking.customer.core.domain.Customer;
import br.com.smart_parking.customer.core.port.out.CustomerPortOut;
import br.com.smart_parking.customer.infrastructure.mapper.CustomerPersistenceMapper;
import br.com.smart_parking.customer.infrastructure.persistence.postgresql.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CustomerAdapter implements CustomerPortOut {

    private final CustomerRepository repository;
    private final CustomerPersistenceMapper mapper;

    @Override
    public void save(Customer customer) {
        repository.save(mapper.toEntity(customer));
    }

    @Override
    public Optional<Customer> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Customer> findAll() {
        return repository.findAll(Sort.by("name")).stream().map(mapper::toDomain).toList();
    }

    @Override
    public boolean existsByCpf(String cpf) {
        return repository.existsByCpf(cpf);
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public boolean existsByEmailAndIdNot(String email, UUID id) {
        return repository.existsByEmailAndIdNot(email, id);
    }
}
