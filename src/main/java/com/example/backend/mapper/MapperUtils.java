package com.example.backend.mapper;

import com.example.backend.dtos.AccountDto;
import com.example.backend.dtos.CustomerDto;
import com.example.backend.dtos.DocumentTypeDto;
import com.example.backend.enums.AccountStatus;
import com.example.backend.model.AccountEntity;
import com.example.backend.model.CustomerEntity;
import com.example.backend.model.DocumentTypeEntity;

public class MapperUtils {


    public static CustomerEntity dtoToEntityCustomer(CustomerDto dto) {
        if (dto == null) return null;

        DocumentTypeEntity documentTypeEntity = DocumentTypeEntity.builder()
                .id(dto.getDocumentTypeDto().getId())
                .code(dto.getDocumentTypeDto().getCode())
                .build();

        return CustomerEntity.builder()
                .documentType(documentTypeEntity)
                .documentNumber(dto.getDocumentNumber())
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .build();
    }

    public static CustomerDto entityToDtoCustomer(CustomerEntity entity) {
        if (entity == null) return null;

        DocumentTypeDto documentTypeDto = DocumentTypeDto.builder()
                .id(entity.getDocumentType().getId())
                .code(entity.getDocumentType().getCode())
                .build();

        return CustomerDto.builder()
                .customerId(entity.getId())
                .documentTypeDto(documentTypeDto)
                .documentNumber(entity.getDocumentNumber())
                .fullName(entity.getFullName())
                .email(entity.getEmail())
                .build();
    }

    public static AccountEntity dtoToEntityAccount(AccountDto dto) {
        if (dto == null) return null;

        AccountEntity entity = AccountEntity.builder()
                .id(dto.getId())
                .accountNumber(dto.getAccountNumber())
                .customer(CustomerEntity.builder()
                        .id(dto.getCustomerId())
                        .build())
                .build();

        if (dto.getStatus() != null) {
            entity = entity.toBuilder().status(AccountStatus.valueOf(dto.getStatus())).build();
        }

        return entity;
    }

    public static AccountDto entityToDtoAccount(AccountEntity entity) {
        if (entity == null) return null;

        return AccountDto.builder()
                .id(entity.getId())
                .customerId(entity.getCustomer() != null ? entity.getCustomer().getId() : null)
                .accountNumber(entity.getAccountNumber())
                .status(entity.getStatus() != null ? entity.getStatus().name() : null)
                .build();
    }

    public static DocumentTypeDto entityToDtoDocumentType(DocumentTypeEntity entity) {
        if (entity == null) return null;

        return DocumentTypeDto.builder()
                .id(entity.getId())
                .code(entity.getCode())
                .description(entity.getDescription())
                .build();
    }
}
