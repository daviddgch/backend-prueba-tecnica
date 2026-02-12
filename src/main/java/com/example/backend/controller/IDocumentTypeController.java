package com.example.backend.controller;

import com.example.backend.dtos.DocumentTypeDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/document-types")
public interface IDocumentTypeController {

    @GetMapping
    ResponseEntity<List<DocumentTypeDto>> getAll();
}

