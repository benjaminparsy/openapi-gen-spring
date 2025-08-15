package com.benjamin.parsy.ogs.book.rest;

import com.benjamin.parsy.ogs.book.BookService;
import com.benjamin.parsy.ogs.shared.service.GenericPageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookRestControllerImpl implements BookRestController {

    private final BookService bookService;
    private final BookMapper bookMapper;
    private final GenericPageMapper genericPageMapper;

    @Override
    public ResponseEntity<Page<BookDto>> getBooks(Pageable pageable) {
        return ResponseEntity.ok(genericPageMapper.mapPage(bookService.findAll(pageable), bookMapper::toDto));
    }

}
