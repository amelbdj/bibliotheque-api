
package com.example.bibliotheque_api.dto;

public record LivreAvecFicheDto(
    Long id,
    String title,
    String resume,
    String langue
) {}
