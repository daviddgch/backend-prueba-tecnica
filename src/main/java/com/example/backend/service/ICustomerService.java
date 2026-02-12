package com.example.backend.service;

import com.example.backend.dtos.CustomerDto;

import java.util.List;

public interface ICustomerService {

    CustomerDto createCustomer(CustomerDto customerDto);

    List<CustomerDto> getAllCustomer();

    public boolean  existsCustomer(Long customerId);
    }
