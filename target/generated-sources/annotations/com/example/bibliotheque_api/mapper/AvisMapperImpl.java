package com.example.bibliotheque_api.mapper;

import com.example.bibliotheque_api.dto.AvisRequestDto;
import com.example.bibliotheque_api.dto.AvisResponseDto;
import com.example.bibliotheque_api.models.Avis;
import com.example.bibliotheque_api.models.Livre;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-07T20:42:06+0100",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.12.1 (Eclipse Adoptium)"
)
@Component
public class AvisMapperImpl implements AvisMapper {

    @Override
    public AvisResponseDto toDto(Avis avis) {
        if ( avis == null ) {
            return null;
        }

        Long livreId = null;
        Long id = null;
        String commentaire = null;
        int note = 0;

        livreId = avisLivreId( avis );
        id = avis.getId();
        commentaire = avis.getCommentaire();
        note = avis.getNote();

        AvisResponseDto avisResponseDto = new AvisResponseDto( id, commentaire, note, livreId );

        return avisResponseDto;
    }

    @Override
    public Avis toEntity(AvisRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Avis avis = new Avis();

        avis.setCommentaire( dto.commentaire() );
        if ( dto.note() != null ) {
            avis.setNote( dto.note() );
        }

        return avis;
    }

    private Long avisLivreId(Avis avis) {
        Livre livre = avis.getLivre();
        if ( livre == null ) {
            return null;
        }
        return livre.getId();
    }
}
