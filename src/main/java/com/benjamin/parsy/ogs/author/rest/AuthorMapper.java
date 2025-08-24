package com.benjamin.parsy.ogs.author.rest;

import com.benjamin.parsy.ogs.author.Author;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    Author toEntity(AuthorRequestDto authorRequestDto);

    AuthorResponseDto toDto(Author author);

}
