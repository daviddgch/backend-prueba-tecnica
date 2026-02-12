package com.example.backend.repository;

import com.example.backend.model.DocumentTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentTypeRepository extends JpaRepository<DocumentTypeEntity, Long> {
    // JpaRepository ya incluye findAll(), no necesitamos código extra aquí
}
