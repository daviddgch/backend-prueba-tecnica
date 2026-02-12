package com.example.backend.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentTypeDto {

    @NotNull(message = "El ID del tipo de documento es obligatorio")
    private Long id;

    private String code;

    private String description;
}
