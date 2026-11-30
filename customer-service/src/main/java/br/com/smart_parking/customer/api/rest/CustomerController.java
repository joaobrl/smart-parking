package br.com.smart_parking.customer.api.rest;

import br.com.smart_parking.customer.core.port.in.dto.CustomerRequestDto;
import br.com.smart_parking.customer.core.port.out.dto.CustomerResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@RequestMapping("/smart-parking/clientes")
public interface CustomerController {

    @PostMapping
    ResponseEntity<CustomerResponseDto> registerCustomer(@Valid @RequestBody CustomerRequestDto request, UriComponentsBuilder uri);

    @GetMapping
    ResponseEntity<List<CustomerResponseDto>> listCustomers();

    @GetMapping("/{id}")
    ResponseEntity<CustomerResponseDto> findCustomer(@PathVariable UUID id);

    @PutMapping("/{id}")
    ResponseEntity<CustomerResponseDto> updateCustomer(@PathVariable UUID id, @Valid @RequestBody CustomerRequestDto request);
}
