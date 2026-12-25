package tech.buildrun.customerconnect.service;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tech.buildrun.customerconnect.entity.CustomerEntity;

@Service
public class CustomerService {
    //=======================================================
    // DEPENDENCY INJECTION
    //=======================================================
    private final CustomerService customerService;

    public CustomerService(CustomerService customerService) {
        this.customerService = customerService;
    }
    //=======================================================
    // SERVICE HTTP METHODS
    //=======================================================
    public Page<CustomerEntity> findAll(){
        return null;
    }

}
