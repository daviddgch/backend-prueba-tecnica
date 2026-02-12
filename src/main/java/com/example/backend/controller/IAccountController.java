package com.example.backend.controller;

import com.example.backend.dtos.AccountDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/accounts")
public interface IAccountController {

    @PostMapping
    ResponseEntity<AccountDto> createAccount(@Valid  @RequestBody AccountDto account);

    @GetMapping
    ResponseEntity<List<AccountDto>> getAccountsByCustomer(
            @RequestParam(name = "customerId", required = true) Long customerId
    );
}
