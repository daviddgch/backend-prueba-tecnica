package com.example.backend.service.impl;

import com.example.backend.dtos.AccountDto;
import com.example.backend.exceptions.ResourceNotFoundException;
import com.example.backend.mapper.MapperUtils;
import com.example.backend.repository.AccountRepository;
import com.example.backend.service.IAccountService;
import com.example.backend.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements IAccountService {

    private final AccountRepository accountRepository;
    private final ICustomerService  customerService;

    @Autowired
    public AccountServiceImpl(AccountRepository accountRepository, ICustomerService customerService) {
        this.accountRepository = accountRepository;
        this.customerService = customerService;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        if(!customerService.existsCustomer(accountDto.getCustomerId())){
            throw new ResourceNotFoundException("No se encontro el cliente");
        }
        accountDto.setAccountNumber(String.valueOf(accountRepository.getNextAccountNumber()));
        return MapperUtils.entityToDtoAccount(accountRepository.save(MapperUtils.dtoToEntityAccount(accountDto)));
    }

    @Override
    public List<AccountDto> getAccountsByCustomer(Long customerId) {
        return accountRepository.findAllByCustomerIdCustom(customerId).stream().map(MapperUtils::entityToDtoAccount).toList();
    }
}
