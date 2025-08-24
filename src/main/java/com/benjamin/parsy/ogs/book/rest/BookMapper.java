package com.benjamin.parsy.ogs.book.rest;

import com.benjamin.parsy.ogs.book.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {

    Book toEntity(BookRequestDto bookRequestDto);

    BookResponseDto toDto(Book book);

}
