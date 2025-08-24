package com.benjamin.parsy.ogs.error;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.Map;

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

    @JsonProperty("details")
    @Schema(description = "Error details", example = "American")
    private Map<String, String> details;

}
