package tech.buildrun.customerconnect.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.buildrun.customerconnect.entity.CustomerEntity;

@RestController
@RequestMapping("/users")
public class CustomerController {

    @GetMapping
    public ResponseEntity<Page<CustomerEntity>> findAll(){

        return ResponseEntity.ok().build();
    }
}
