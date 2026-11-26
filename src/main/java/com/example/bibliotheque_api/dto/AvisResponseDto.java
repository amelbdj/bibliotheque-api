package com.example.bibliotheque_api.dto;

public record AvisResponseDto(

        Long id,
        String commentaire,
        int note,
        Long livreId

) {
}