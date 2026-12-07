package com.example.bibliotheque_api.mapper;

import com.example.bibliotheque_api.models.Avis;
import com.example.bibliotheque_api.dto.AvisRequestDto;
import com.example.bibliotheque_api.dto.AvisResponseDto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AvisMapper {

    @Mapping(source = "livre.id", target = "livreId")
    AvisResponseDto toDto(Avis avis);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "livre", ignore = true)
    Avis toEntity(AvisRequestDto dto);
}