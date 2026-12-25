package tech.buildrun.customerconnect.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.buildrun.customerconnect.dto.ApiResponse;
import tech.buildrun.customerconnect.dto.CreateCustomerDto;
import tech.buildrun.customerconnect.dto.PaginationResponse;
import tech.buildrun.customerconnect.dto.UpdateCustomerDto;
import tech.buildrun.customerconnect.entity.CustomerEntity;
import tech.buildrun.customerconnect.service.CustomerService;

import java.net.URI;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<CustomerEntity>> findAll(
            @RequestParam(name = "page", defaultValue = "0") Integer page,
            @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(name = "cpf", required = false) String cpf,
            @RequestParam(name = "email", required = false) String email){

        var pageResponse = customerService.findAll(page, pageSize, cpf, email);

        return ResponseEntity.ok(new ApiResponse<>(
                pageResponse.getContent(),
                new PaginationResponse(
                        pageResponse.getNumber(),
                        pageResponse.getSize(),
                        pageResponse.getTotalElements(),
                        pageResponse.getTotalPages())
        ));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<CustomerEntity> deleteCustomer(@PathVariable Long id){

        var deleted = customerService.deleteCustomer(id);

        return deleted ?
                ResponseEntity.noContent().build() :
                ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<CustomerEntity> createCustomer(
            @RequestBody CreateCustomerDto dto){

        var customer = customerService.createCustomer(dto);

        return ResponseEntity.created(URI.create("/customers/" + customer.getCustomerId())).build();
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<CustomerEntity> updateCustomer(
            @PathVariable Long id,
            @RequestBody UpdateCustomerDto dto) {

        customerService.updateCustomer(id, dto);

        return ResponseEntity.noContent().build();
    }
}
