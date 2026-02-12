package com.example.backend.service;

import com.example.backend.dtos.AccountDto;
import com.example.backend.dtos.CustomerDto;

import java.util.List;

public interface IAccountService {

    AccountDto createAccount(AccountDto customerDto);

    List<AccountDto> getAccountsByCustomer(Long customerId);
}
