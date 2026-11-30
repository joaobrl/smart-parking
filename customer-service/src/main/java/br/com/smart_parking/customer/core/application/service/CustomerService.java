package br.com.smart_parking.customer.core.application.service;

import br.com.smart_parking.customer.core.domain.Cpf;
import br.com.smart_parking.customer.core.domain.Customer;
import br.com.smart_parking.customer.core.domain.exception.BusinessException;
import br.com.smart_parking.customer.core.domain.exception.NotFoundException;
import br.com.smart_parking.customer.core.mapper.CustomerWebMapper;
import br.com.smart_parking.customer.core.port.in.CustomerPortIn;
import br.com.smart_parking.customer.core.port.in.dto.CustomerRequestDto;
import br.com.smart_parking.customer.core.port.out.CustomerEventPortOut;
import br.com.smart_parking.customer.core.port.out.CustomerPortOut;
import br.com.smart_parking.customer.core.port.out.dto.CustomerResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerService implements CustomerPortIn {

    private final CustomerPortOut customerPortOut;
    private final CustomerEventPortOut customerEventPortOut;
    private final CustomerWebMapper mapper;

    @Override
    public CustomerResponseDto registerCustomer(CustomerRequestDto request) {
        String cpf = Cpf.normalize(request.cpf());
        if (customerPortOut.existsByCpf(cpf)) {
            throw new BusinessException("Já existe um cliente cadastrado com este CPF.");
        }
        if (customerPortOut.existsByEmail(request.email().toLowerCase())) {
            throw new BusinessException("Já existe um cliente cadastrado com este e-mail.");
        }
        var customer = new Customer(request.name(), cpf, request.email(), request.phone(), request.birthDate(),
                request.disabilityCredential());
        customerPortOut.save(customer);
        customerEventPortOut.publishCustomerCreated(customer);
        log.info("Cliente cadastrado: id={}", customer.getId());
        return mapper.toResponse(customer);
    }

    @Override
    public List<CustomerResponseDto> listCustomers() {
        return customerPortOut.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    public CustomerResponseDto findCustomer(UUID id) {
        return mapper.toResponse(getCustomer(id));
    }

    @Override
    public CustomerResponseDto updateCustomer(UUID id, CustomerRequestDto request) {
        var customer = getCustomer(id);
        if (!customer.getCpf().equals(Cpf.normalize(request.cpf()))) {
            throw new BusinessException("O CPF do cliente não pode ser alterado.");
        }
        if (customerPortOut.existsByEmailAndIdNot(request.email().toLowerCase(), id)) {
            throw new BusinessException("Já existe um cliente cadastrado com este e-mail.");
        }
        customer.update(request.name(), request.email(), request.phone(), request.birthDate(), request.disabilityCredential());
        customerPortOut.save(customer);
        log.info("Cliente atualizado: id={}", id);
        return mapper.toResponse(customer);
    }

    private Customer getCustomer(UUID id) {
        return customerPortOut.findById(id)
                .orElseThrow(() -> new NotFoundException("Cliente com id " + id + " não encontrado."));
    }
}
