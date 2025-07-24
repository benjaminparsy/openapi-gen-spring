package com.benjamin.parsy.ogs.book.web;

import com.benjamin.parsy.ogs.book.BookService;
import com.benjamin.parsy.ogs.error.StandardErrorResponses;
import com.benjamin.parsy.ogs.utils.HttpUtils;
import com.benjamin.parsy.ogs.utils.OpenApiUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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

    @Operation(summary = "Get books", responses = {
            @ApiResponse(responseCode = HttpUtils.Status.OK, description = "Get all books",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            array = @ArraySchema(schema = @Schema(implementation = BookDto.class))
                    )
            )
    })
    @StandardErrorResponses
    @Tag(name = OpenApiUtils.TagKey.BOOK)
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<BookDto>> getBooks() {
        return ResponseEntity.ok(bookMapper.toDtoList(bookService.findAll()));
    }

}
