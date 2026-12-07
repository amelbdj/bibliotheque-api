package com.example.bibliotheque_api.mapper;

import com.example.bibliotheque_api.dto.LivreRequestDto;
import com.example.bibliotheque_api.dto.LivreResponseDto;
import com.example.bibliotheque_api.models.Livre;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-07T20:42:05+0100",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.12.1 (Eclipse Adoptium)"
)
@Component
public class LivreMapperImpl implements LivreMapper {

    @Override
    public LivreResponseDto toDto(Livre livre) {
        if ( livre == null ) {
            return null;
        }

        Long id = null;
        String title = null;
        String author = null;
        double price = 0.0d;

        id = livre.getId();
        title = livre.getTitle();
        author = livre.getAuthor();
        price = livre.getPrice();

        LivreResponseDto livreResponseDto = new LivreResponseDto( id, title, author, price );

        return livreResponseDto;
    }

    @Override
    public Livre toEntity(LivreRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Livre livre = new Livre();

        livre.setTitle( dto.title() );
        livre.setAuthor( dto.author() );
        livre.setPrice( dto.price() );

        return livre;
    }
}
