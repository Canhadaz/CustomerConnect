package tech.buildrun.customerconnect.service;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tech.buildrun.customerconnect.dto.CreateCustomerDto;
import tech.buildrun.customerconnect.entity.CustomerEntity;
import tech.buildrun.customerconnect.repository.CustomerRepository;

import java.time.LocalDateTime;

@Service
public class CustomerService {
    //=======================================================
    // DEPENDENCY INJECTION
    //=======================================================
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    //=======================================================
    // SERVICE HTTP METHODS
    //=======================================================
    public Page<CustomerEntity> findAll(){
        return null;
    }

    public CustomerEntity createCustomer(CreateCustomerDto dto){

        var customer = new CustomerEntity();

        customer.setName(dto.name());
        customer.setCpf(dto.cpf());
        customer.setEmail(dto.email());
        customer.setNumber(dto.number());
        customer.setCreatedAt(LocalDateTime.now());

        return customerRepository.save(customer);
    }
}
