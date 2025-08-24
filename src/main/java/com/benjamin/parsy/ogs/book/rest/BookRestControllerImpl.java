package com.benjamin.parsy.ogs.book.rest;

import com.benjamin.parsy.ogs.author.Author;
import com.benjamin.parsy.ogs.author.AuthorService;
import com.benjamin.parsy.ogs.book.Book;
import com.benjamin.parsy.ogs.book.BookService;
import com.benjamin.parsy.ogs.shared.exception.OgsRestException;
import com.benjamin.parsy.ogs.shared.service.GenericPageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookRestControllerImpl implements BookRestController {

    private final BookService bookService;
    private final AuthorService authorService;
    private final BookMapper bookMapper;
    private final GenericPageMapper genericPageMapper;

    @Override
    public ResponseEntity<Page<BookResponseDto>> getBooks(Pageable pageable) {
        return ResponseEntity.ok(genericPageMapper.mapPage(bookService.findAll(pageable), bookMapper::toDto));
    }

    @Override
    public ResponseEntity<BookResponseDto> createBook(BookRequestDto bookRequestDto) {

        Optional<Author> author = authorService.findById(bookRequestDto.getAuthorId());

        if (author.isEmpty()) {
            String errorMessage = String.format("Author with id %s not found", bookRequestDto.getAuthorId());
            throw new OgsRestException(errorMessage, HttpStatus.BAD_REQUEST);
        }

        Book book = bookMapper.toEntity(bookRequestDto);
        book.setAuthor(author.get());
        book = bookService.save(book);

        return ResponseEntity.ok(bookMapper.toDto(book));
    }

}
