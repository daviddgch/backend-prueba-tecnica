package com.example.backend.controller.impl;


import com.example.backend.controller.IAccountController;
import com.example.backend.dtos.AccountDto;
import com.example.backend.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AccountControllerImpl implements IAccountController {

    private IAccountService accountService;

    @Autowired
    public AccountControllerImpl(IAccountService accountService) {
        this.accountService = accountService;
    }

    @Override
    public ResponseEntity<AccountDto> createAccount(AccountDto account) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.createAccount(account));
    }

    @Override
    public ResponseEntity<List<AccountDto>> getAccountsByCustomer(Long customerId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.getAccountsByCustomer(customerId));
    }
}
