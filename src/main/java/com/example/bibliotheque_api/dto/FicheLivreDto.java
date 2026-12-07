
package com.example.bibliotheque_api.dto;

import jakarta.validation.constraints.NotBlank;

public record FicheLivreDto(
    @NotBlank String resume,
    @NotBlank String langue
) {}
