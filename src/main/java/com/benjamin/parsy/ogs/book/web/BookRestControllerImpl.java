package com.benjamin.parsy.ogs.book.web;

import com.benjamin.parsy.ogs.book.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookRestControllerImpl implements BookRestController {

    private final BookService bookService;
    private final BookMapper bookMapper;

    @Override
    public ResponseEntity<List<BookDto>> getBooks() {
        return ResponseEntity.ok(bookMapper.toDtoList(bookService.findAll()));
    }

}
