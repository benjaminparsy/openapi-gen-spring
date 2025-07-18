package com.benjamin.parsy.ogs.book.web;

import com.benjamin.parsy.ogs.book.BookService;
import com.benjamin.parsy.ogs.utils.TagUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookRestController {

    private final BookService bookService;
    private final BookMapper bookMapper;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(description = "Get all books", summary = "Get books")
    @Tag(name = TagUtils.BOOK)
    public ResponseEntity<List<BookDto>> getBooks() {
        return ResponseEntity.ok(bookMapper.toDtoList(bookService.findAll()));
    }

}
