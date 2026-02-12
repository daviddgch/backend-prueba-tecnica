package com.example.backend.service.impl;

import com.example.backend.dtos.CustomerDto;
import com.example.backend.exceptions.AlreadyExistsException;
import com.example.backend.mapper.MapperUtils;
import com.example.backend.repository.CustomerRepository;
import com.example.backend.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements ICustomerService {

    private final CustomerRepository customerRepository;

    @Autowired
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerDto createCustomer(CustomerDto customerDto) {
        if (existsCustomerByDocument(customerDto.getDocumentNumber())) {
            throw new AlreadyExistsException("Customer with document number " + customerDto.getDocumentNumber() + " already exists");
        }
        return MapperUtils.entityToDtoCustomer(customerRepository.save(MapperUtils.dtoToEntityCustomer(customerDto)));
    }

    public List<CustomerDto> getAllCustomer() {
        return customerRepository.findAll().stream().map(MapperUtils::entityToDtoCustomer).toList();
    }

    public boolean  existsCustomer(Long customerId) {
        return customerRepository.existsById(customerId);
    }

    private boolean  existsCustomerByDocument(String document) {
        return customerRepository.existsByDocumentNumber(document);
    }
}
