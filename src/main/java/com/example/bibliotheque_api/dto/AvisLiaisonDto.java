package com.example.bibliotheque_api.dto;

import jakarta.validation.constraints.NotNull;

public record AvisLiaisonDto(

        @NotNull(message = "L'id du livre est obligatoire") Long livreId

) {
}