package com.benjamin.parsy.ogs.error;

import com.benjamin.parsy.ogs.utils.HttpUtils;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.MediaType;

import java.lang.annotation.*;

@Documented
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@ApiResponses(value = {
        @ApiResponse(responseCode = HttpUtils.Status.BAD_REQUEST,
                description = HttpUtils.Description.BAD_REQUEST,
                content = @Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = @Schema(
                                implementation = ErrorDto.class))),
        @ApiResponse(responseCode = HttpUtils.Status.NOT_FOUND,
                description = HttpUtils.Description.NOT_FOUND,
                content = @Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = @Schema(
                                implementation = ErrorDto.class))),
        @ApiResponse(responseCode = HttpUtils.Status.INTERNAL_SERVER_ERROR,
                description = HttpUtils.Description.INTERNAL_SERVER_ERROR,
                content = @Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = @Schema(
                                implementation = ErrorDto.class)))
})
public @interface StandardErrorResponses {
}
