package com.benjamin.parsy.ogs.book.rest;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@Schema(description = "BookResponse")
public class BookResponseDto {

    @JsonProperty("id")
    @Schema(description = "Id of the book", example = "1")
    private Long id;

    @JsonProperty("title")
    @Schema(description = "Title of the book", example = "Fahrenheit 451")
    private String title;

    @JsonProperty("genre")
    @Schema(description = "Genre of the book", example = "Dystopian")
    private String genre;

    @JsonProperty("publicationYear")
    @Schema(description = "Year of publication of the book", example = "1953")
    private Integer publicationYear;

    @JsonProperty("isbn")
    @Schema(description = "ISBN of the book", example = "9781451673319")
    private String isbn;

}
