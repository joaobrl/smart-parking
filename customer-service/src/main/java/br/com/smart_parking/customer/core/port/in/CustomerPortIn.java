package br.com.smart_parking.customer.core.port.in;

import br.com.smart_parking.customer.core.port.in.dto.CustomerRequestDto;
import br.com.smart_parking.customer.core.port.out.dto.CustomerResponseDto;

import java.util.List;
import java.util.UUID;

public interface CustomerPortIn {

    CustomerResponseDto registerCustomer(CustomerRequestDto request);

    List<CustomerResponseDto> listCustomers();

    CustomerResponseDto findCustomer(UUID id);

    CustomerResponseDto updateCustomer(UUID id, CustomerRequestDto request);
}
