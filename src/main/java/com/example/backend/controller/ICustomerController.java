package com.example.backend.controller;

import com.example.backend.dtos.CustomerDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/customers")
public interface ICustomerController {

    @PostMapping
    ResponseEntity<CustomerDto> createCustomer(@Valid @RequestBody CustomerDto customerRequest);

    @GetMapping
    ResponseEntity<List<CustomerDto>> getAllCustomers();
}
