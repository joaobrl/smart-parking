package br.com.smart_parking.customer.core.mapper;

import br.com.smart_parking.customer.core.domain.Customer;
import br.com.smart_parking.customer.core.port.out.dto.CustomerResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerWebMapper {

    @Mapping(target = "preferentialType", expression = "java(customer.preferentialType(java.time.LocalDate.now()))")
    CustomerResponseDto toResponse(Customer customer);
}
