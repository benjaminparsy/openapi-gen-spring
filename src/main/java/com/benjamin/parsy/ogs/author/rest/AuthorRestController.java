package com.benjamin.parsy.ogs.author.rest;

import com.benjamin.parsy.ogs.author.Author;
import com.benjamin.parsy.ogs.author.AuthorService;
import com.benjamin.parsy.ogs.shared.exception.OgsRestException;
import com.benjamin.parsy.ogs.utils.OpenApiUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/author")
@RequiredArgsConstructor
public class AuthorRestController {

    private final AuthorService authorService;
    private final AuthorMapper authorMapper;

    @Operation(summary = "Get authors", responses = {
            @ApiResponse(responseCode = "200", description = "Get all authors",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = AuthorDto.class))),
            @ApiResponse(responseCode = "400", ref = "#/components/responses/" + OpenApiUtils.ErrorResponseKey.ERROR_400),
            @ApiResponse(responseCode = "404", ref = "#/components/responses/" + OpenApiUtils.ErrorResponseKey.ERROR_404),
            @ApiResponse(responseCode = "500", ref = "#/components/responses/" + OpenApiUtils.ErrorResponseKey.ERROR_500)
    })
    @Tag(name = OpenApiUtils.TagKey.AUTHOR)
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<AuthorDto>> getAuthors() {
        return ResponseEntity.ok(authorMapper.toDtoList(authorService.findAll()));
    }

    @Operation(summary = "Get author", responses = {
            @ApiResponse(responseCode = "200", description = "Found the author",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = AuthorDto.class))),
            @ApiResponse(responseCode = "400", ref = "#/components/responses/" + OpenApiUtils.ErrorResponseKey.ERROR_400),
            @ApiResponse(responseCode = "404", ref = "#/components/responses/" + OpenApiUtils.ErrorResponseKey.ERROR_404),
            @ApiResponse(responseCode = "500", ref = "#/components/responses/" + OpenApiUtils.ErrorResponseKey.ERROR_500)
    })
    @Tag(name = OpenApiUtils.TagKey.AUTHOR)
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AuthorDto> getAuthor(@Valid @NotNull @Parameter(description = "Id of author to be searched") @PathVariable Long id) {

        Optional<Author> optionalAuthor = authorService.findById(id);

        if (optionalAuthor.isEmpty()) {
            throw new OgsRestException("Author not found with id " + id, HttpStatus.NOT_FOUND);
        }

        return ResponseEntity.ok(authorMapper.toDto(optionalAuthor.get()));
    }

}
