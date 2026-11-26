package com.example.bibliotheque_api.services;

import com.example.bibliotheque_api.dto.AvisRequestDto;
import com.example.bibliotheque_api.dto.AvisResponseDto;
import com.example.bibliotheque_api.mapper.AvisMapper;
import com.example.bibliotheque_api.models.Avis;
import com.example.bibliotheque_api.models.Livre;
import com.example.bibliotheque_api.repository.AvisRepository;
import com.example.bibliotheque_api.repository.LivreRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AvisService {

    private final AvisRepository avisRepository;
    private final LivreRepository livreRepository;
    private final AvisMapper avisMapper;

    public AvisService(AvisRepository avisRepository,
            LivreRepository livreRepository,
            AvisMapper avisMapper) {

        this.avisRepository = avisRepository;
        this.livreRepository = livreRepository;
        this.avisMapper = avisMapper;
    }

    public AvisResponseDto createAvis(AvisRequestDto dto) {

        Livre livre = livreRepository.findById(dto.livreId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Livre introuvable"));

        Avis avis = avisMapper.toEntity(dto);

        avis.setLivre(livre);

        Avis savedAvis = avisRepository.save(avis);

        return avisMapper.toDto(savedAvis);
    }

    public Avis getAvisById(Long id) {
        return avisRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Avis introuvable"));
    }

    public AvisResponseDto updateAvis(Long id, AvisRequestDto dto) {

        Avis existingAvis = getAvisById(id);

        Livre livre = livreRepository.findById(dto.livreId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Livre introuvable"));

        existingAvis.setCommentaire(dto.commentaire());
        existingAvis.setNote(dto.note());
        existingAvis.setLivre(livre);

        return avisMapper.toDto(avisRepository.save(existingAvis));
    }

    public void deleteAvis(Long id) {

        Avis avis = getAvisById(id);

        avisRepository.delete(avis);
    }
}