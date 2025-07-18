package com.benjamin.parsy.ogs.error;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@Schema(description = "Error")
@AllArgsConstructor
@Builder
public class ErrorDto {

    @JsonProperty("message")
    @Schema(description = "Error message", example = "American")
    private String message;

}
