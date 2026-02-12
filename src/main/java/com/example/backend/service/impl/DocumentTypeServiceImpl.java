package com.example.backend.service.impl;

import com.example.backend.dtos.DocumentTypeDto;
import com.example.backend.mapper.MapperUtils;
import com.example.backend.repository.DocumentTypeRepository;
import com.example.backend.service.IDocumentTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentTypeServiceImpl implements IDocumentTypeService {

    private final DocumentTypeRepository repository;

    @Autowired
    public DocumentTypeServiceImpl (DocumentTypeRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<DocumentTypeDto> findAll() {
        return repository.findAll().stream().map(MapperUtils::entityToDtoDocumentType).toList();
    }
}