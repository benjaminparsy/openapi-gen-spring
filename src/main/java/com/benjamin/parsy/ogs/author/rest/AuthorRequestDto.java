package com.benjamin.parsy.ogs.author.rest;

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
@Schema(description = "AuthorRequest")
public class AuthorRequestDto {

    @JsonProperty("name")
    @Schema(description = "Name of the author", example = "Marcus J. Lee")
    @Size(min = 1, max = 200)
    @NotNull
    private String name;

    @JsonProperty("nationality")
    @Schema(description = "Nationality of the author", example = "American")
    @Size(min = 1, max = 200)
    @NotNull
    private String nationality;

    @JsonProperty("birthYear")
    @Schema(description = "Year of birth of the author", example = "1983")
    @NotNull
    private Integer birthYear;

}
