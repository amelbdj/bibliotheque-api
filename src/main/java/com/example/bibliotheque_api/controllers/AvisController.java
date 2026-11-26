package com.example.bibliotheque_api.controllers;

import com.example.bibliotheque_api.dto.AvisRequestDto;
import com.example.bibliotheque_api.dto.AvisResponseDto;
import com.example.bibliotheque_api.services.AvisService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/avis")
public class AvisController {

    private final AvisService avisService;

    public AvisController(AvisService avisService) {
        this.avisService = avisService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AvisResponseDto createAvis(@Valid @RequestBody AvisRequestDto dto) {
        return avisService.createAvis(dto);
    }

    @PutMapping("/{id}")
    public AvisResponseDto updateAvis(@PathVariable Long id,
            @Valid @RequestBody AvisRequestDto dto) {
        return avisService.updateAvis(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAvis(@PathVariable Long id) {
        avisService.deleteAvis(id);
    }
}