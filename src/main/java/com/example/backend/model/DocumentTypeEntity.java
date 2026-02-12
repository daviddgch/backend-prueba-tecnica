package com.example.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "DOCUMENT_TYPE")
@Getter @Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentTypeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "CODE" ,nullable = false, unique = true, length = 10)
    private String code;

    @Column(name = "DESCRIPTION", nullable = false)
    private String description;
}