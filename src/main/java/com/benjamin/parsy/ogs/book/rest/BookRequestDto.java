package com.benjamin.parsy.ogs.book.rest;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@Schema(description = "BookRequest")
public class BookRequestDto {

    @JsonProperty("title")
    @Schema(description = "Title of the book", example = "Fahrenheit 451")
    @NotNull
    @Size(min = 1, max = 200)
    private String title;

    @JsonProperty("genre")
    @Schema(description = "Genre of the book", example = "Dystopian")
    @NotNull
    @Size(min = 1, max = 200)
    private String genre;

    @JsonProperty("publicationYear")
    @Schema(description = "Year of publication of the book", example = "1953")
    @NotNull
    private Integer publicationYear;

    @JsonProperty("isbn")
    @Schema(description = "ISBN of the book", example = "9781451673319")
    @NotNull
    @Size(min = 13, max = 13)
    private String isbn;

    @JsonProperty("authorId")
    @Schema(description = "Author ID of the book", example = "1")
    @NotNull
    private Long authorId;

}
