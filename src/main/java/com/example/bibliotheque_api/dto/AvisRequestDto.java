package com.example.bibliotheque_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

public record AvisRequestDto(

                @NotBlank(message = "Le commentaire est obligatoire") String commentaire,

                @NotNull(message = "La note est obligatoire") @Min(value = 1, message = "La note doit être au minimum de 1") @Max(value = 5, message = "La note doit être au maximum de 5") Integer note

) {
}