package com.benjamin.parsy.ogs.book.web;

import com.benjamin.parsy.ogs.book.Book;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookMapper {

    BookMapper INSTANCE = Mappers.getMapper(BookMapper.class);

    // Simple mapping
    BookDto toDto(Book book);

    Book toEntity(BookDto bookDto);

    // List mapping
    List<BookDto> toDtoList(List<Book> books);

    List<Book> toEntityList(List<BookDto> bookDtos);

}
