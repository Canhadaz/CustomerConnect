package tech.buildrun.customerconnect.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tech.buildrun.customerconnect.dto.CreateCustomerDto;
import tech.buildrun.customerconnect.dto.UpdateCustomerDto;
import tech.buildrun.customerconnect.entity.CustomerEntity;
import tech.buildrun.customerconnect.repository.CustomerRepository;

import java.time.LocalDateTime;

import static java.util.Objects.isNull;
import static org.springframework.util.StringUtils.hasText;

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

    // GET (all) - pagination
    public Page<CustomerEntity> findAll(Integer page,
                                        Integer pageSize,
                                        String cpf,
                                        String email){

        if (hasText(cpf) && !isNull(email)){
            return customerRepository.findByCpfAndEmail(cpf, email, PageRequest.of(page,pageSize));
        }
        if (hasText(cpf)){
            return customerRepository.findByCpf(cpf, PageRequest.of(page, pageSize));
        }
        if (hasText(email)){
            return customerRepository.findByEmail(email, PageRequest.of(page, pageSize));
        }

        return customerRepository.findAll(PageRequest.of(page, pageSize));
    }
    // POST
    public CustomerEntity createCustomer(CreateCustomerDto dto){
        // cpfs gerados para exemplo:
        // 273.033.370-32 | 016.568.870-02 | 172.865.280-41 | 777.894.930-00
        var customer = new CustomerEntity();

        customer.setName(dto.name());
        customer.setCpf(dto.cpf());
        customer.setEmail(dto.email());
        customer.setNumber(dto.number());
        customer.setCreatedAt(LocalDateTime.now());

        return customerRepository.save(customer);
    }
    // Delete
    public boolean deleteCustomer(Long id) {
        if (customerRepository.existsById(id)){
            customerRepository.deleteById(id);
            return true;
        }
        return false;
    }
    // Put
    public CustomerEntity updateCustomer(Long id, UpdateCustomerDto dto) {
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found"));

        customer.setName(dto.name());
        customer.setCpf(dto.cpf());
        customer.setEmail(dto.email());
        customer.setNumber(dto.number());
        customer.setUpdatedAt(LocalDateTime.now());

        return customerRepository.save(customer);
    }
}
