package com.benjamin.parsy.ogs.book.web;

import com.benjamin.parsy.ogs.book.BookService;
import com.benjamin.parsy.ogs.utils.OpenApiUtils;
import io.swagger.v3.oas.annotations.Operation;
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

    @Operation(summary = "Get all books", responses = {
            @ApiResponse(responseCode = "200", description = "Get books",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BookDto.class))),
            @ApiResponse(responseCode = "400", ref = "#/components/responses/" + OpenApiUtils.ErrorResponseKey.ERROR_400),
            @ApiResponse(responseCode = "404", ref = "#/components/responses/" + OpenApiUtils.ErrorResponseKey.ERROR_404),
            @ApiResponse(responseCode = "500", ref = "#/components/responses/" + OpenApiUtils.ErrorResponseKey.ERROR_500)
    })
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Tag(name = OpenApiUtils.TagKey.BOOK)
    public ResponseEntity<List<BookDto>> getBooks() {
        return ResponseEntity.ok(bookMapper.toDtoList(bookService.findAll()));
    }

}
