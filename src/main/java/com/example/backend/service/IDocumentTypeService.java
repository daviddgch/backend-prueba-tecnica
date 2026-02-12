package com.example.backend.service;

import com.example.backend.dtos.DocumentTypeDto;

import java.util.List;

public interface IDocumentTypeService {
    List<DocumentTypeDto> findAll();
}
