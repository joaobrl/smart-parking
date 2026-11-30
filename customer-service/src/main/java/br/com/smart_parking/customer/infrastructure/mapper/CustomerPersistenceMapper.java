package br.com.smart_parking.customer.infrastructure.mapper;

import br.com.smart_parking.customer.core.domain.Customer;
import br.com.smart_parking.customer.infrastructure.persistence.postgresql.entity.CustomerEntity;
import org.springframework.stereotype.Component;

@Component
public class CustomerPersistenceMapper {

    public CustomerEntity toEntity(Customer customer) {
        var entity = new CustomerEntity();
        entity.setId(customer.getId());
        entity.setName(customer.getName());
        entity.setCpf(customer.getCpf());
        entity.setEmail(customer.getEmail());
        entity.setPhone(customer.getPhone());
        entity.setBirthDate(customer.getBirthDate());
        entity.setDisabilityCredential(customer.getDisabilityCredential());
        entity.setCreatedAt(customer.getCreatedAt());
        entity.setUpdatedAt(customer.getUpdatedAt());
        return entity;
    }

    public Customer toDomain(CustomerEntity entity) {
        return new Customer(
                entity.getId(),
                entity.getName(),
                entity.getCpf(),
                entity.getEmail(),
                entity.getPhone(),
                entity.getBirthDate(),
                entity.getDisabilityCredential(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
