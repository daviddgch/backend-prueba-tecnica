package com.example.backend.controller.impl;

import com.example.backend.controller.IDocumentTypeController;
import com.example.backend.dtos.DocumentTypeDto;
import com.example.backend.service.IDocumentTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DocumentTypeController implements IDocumentTypeController {

    private final IDocumentTypeService service;

    @Autowired
    public DocumentTypeController (IDocumentTypeService service) {
        this.service = service;
    }

    @Override
    public ResponseEntity<List<DocumentTypeDto>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }
}
