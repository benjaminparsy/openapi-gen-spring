package com.benjamin.parsy.ogs.author.rest;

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
@Schema(description = "Author")
public class AuthorDto {

    @JsonProperty("name")
    @Schema(description = "Name of the author", example = "Marcus J. Lee")
    private String name;

    @JsonProperty("nationality")
    @Schema(description = "Nationality of the author", example = "American")
    private String nationality;

    @JsonProperty("birthYear")
    @Schema(description = "Year of birth of the author", example = "1983")
    private Integer birthYear;

}
