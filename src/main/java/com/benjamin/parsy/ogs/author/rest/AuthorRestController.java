package com.benjamin.parsy.ogs.author.rest;

import com.benjamin.parsy.ogs.author.AuthorService;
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
@RequestMapping("/author")
@RequiredArgsConstructor
public class AuthorRestController {

    private final AuthorService authorService;
    private final AuthorMapper authorMapper;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(description = "Get all authors", summary = "Get authors")
    @Tag(name = TagUtils.AUTHOR)
    public ResponseEntity<List<AuthorDto>> getAuthors() {
        return ResponseEntity.ok(authorMapper.toDtoList(authorService.findAll()));
    }

}
