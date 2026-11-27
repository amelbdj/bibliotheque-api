package com.example.bibliotheque_api.controllers;

import com.example.bibliotheque_api.dto.AvisRequestDto;
import com.example.bibliotheque_api.dto.AvisResponseDto;
import com.example.bibliotheque_api.services.AvisService;
import com.example.bibliotheque_api.dto.AvisLiaisonDto;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class AvisController {

    private final AvisService avisService;

    public AvisController(AvisService avisService) {
        this.avisService = avisService;
    }

    @PostMapping("/livres/{livreId}/avis")
    @ResponseStatus(HttpStatus.CREATED)
    public AvisResponseDto createAvis(
            @PathVariable Long livreId,
            @Valid @RequestBody AvisRequestDto dto) {

        return avisService.createAvis(livreId, dto);
    }

    @PutMapping("/avis/{id}/livre")
    public AvisResponseDto updateAvis(
            @PathVariable Long id,
            @Valid @RequestBody AvisLiaisonDto dto) {

        return avisService.updateAvis(id, dto);
    }

    @DeleteMapping("/avis/{id}/livre")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void detachAvis(@PathVariable Long id) {
        avisService.detachAvis(id);
    }
}