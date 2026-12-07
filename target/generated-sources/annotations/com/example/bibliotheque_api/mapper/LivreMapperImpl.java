package com.example.bibliotheque_api.mapper;

import com.example.bibliotheque_api.dto.LivreRequestDto;
import com.example.bibliotheque_api.dto.LivreResponseDto;
import com.example.bibliotheque_api.models.Livre;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-07T21:16:57+0100",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.47.0.v20261110-0558, environment: Java 25.0.5.1 (Eclipse Adoptium)"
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

        livre.setAuthor( dto.author() );
        livre.setPrice( dto.price() );
        livre.setTitle( dto.title() );

        return livre;
    }
}
