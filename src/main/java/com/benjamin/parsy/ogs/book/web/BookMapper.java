package com.benjamin.parsy.ogs.book.web;

import com.benjamin.parsy.ogs.book.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {

    BookDto toDto(Book book);

}
