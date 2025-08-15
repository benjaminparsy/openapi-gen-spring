package com.benjamin.parsy.ogs.author.rest;

import com.benjamin.parsy.ogs.author.Author;
import com.benjamin.parsy.ogs.author.AuthorService;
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

@RequestMapping("/author")
@RestController
@RequiredArgsConstructor
public class AuthorRestControllerImpl implements AuthorRestController {

    private final AuthorService authorService;
    private final AuthorMapper authorMapper;
    private final GenericPageMapper genericPageMapper;

    @Override
    public ResponseEntity<Page<AuthorDto>> getAuthors(Pageable pageable) {
        return ResponseEntity.ok(genericPageMapper.mapPage(authorService.findAll(pageable), authorMapper::toDto));
    }

    @Override
    public ResponseEntity<AuthorDto> getAuthor(Long id) {

        Optional<Author> optionalAuthor = authorService.findById(id);

        if (optionalAuthor.isEmpty()) {
            throw new OgsRestException("Author not found with id " + id, HttpStatus.NOT_FOUND);
        }

        return ResponseEntity.ok(authorMapper.toDto(optionalAuthor.get()));
    }

}
