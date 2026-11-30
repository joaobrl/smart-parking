package br.com.smart_parking.customer.api.rest;

import br.com.smart_parking.customer.core.port.in.CustomerPortIn;
import br.com.smart_parking.customer.core.port.in.dto.CustomerRequestDto;
import br.com.smart_parking.customer.core.port.out.dto.CustomerResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class CustomerControllerImpl implements CustomerController {

    private final CustomerPortIn customerPortIn;

    @Override
    public ResponseEntity<CustomerResponseDto> registerCustomer(CustomerRequestDto request, UriComponentsBuilder uriBuilder) {
        var customer = customerPortIn.registerCustomer(request);
        var uri = uriBuilder.path("/smart-parking/clientes/{id}").buildAndExpand(customer.id()).toUri();
        return ResponseEntity.created(uri).body(customer);
    }

    @Override
    public ResponseEntity<List<CustomerResponseDto>> listCustomers() {
        return ResponseEntity.ok(customerPortIn.listCustomers());
    }

    @Override
    public ResponseEntity<CustomerResponseDto> findCustomer(UUID id) {
        return ResponseEntity.ok(customerPortIn.findCustomer(id));
    }

    @Override
    public ResponseEntity<CustomerResponseDto> updateCustomer(UUID id, CustomerRequestDto request) {
        return ResponseEntity.ok(customerPortIn.updateCustomer(id, request));
    }
}
