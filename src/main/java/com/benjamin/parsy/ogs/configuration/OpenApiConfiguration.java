package com.benjamin.parsy.ogs.configuration;

import com.benjamin.parsy.ogs.utils.OpenApiUtils;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;

import java.util.List;

@Configuration
public class OpenApiConfiguration {

    private static final String APP_NAME = "OGS BE";

    private final String appVersion;

    public OpenApiConfiguration(@Value("${spring.application.version}") String appVersion) {
        this.appVersion = appVersion;
    }

    private static List<Tag> getTags() {

        return OpenApiUtils.TagKey.getTags().stream()
                .map(tag -> new Tag()
                        .name(tag)
                        .description(String.format("%s operations", tag))
                )
                .toList();
    }

    private Info getInfo() {

        return new Info()
                .title(String.format("%s API", APP_NAME))
                .version(appVersion)
                .description(String.format("%s - API Swagger documentation", APP_NAME));
    }

    private static Components addErrorComponents() {

        return new Components()
                .addResponses(OpenApiUtils.ErrorResponseKey.ERROR_400, addApiErrorResponse(HttpStatus.BAD_REQUEST.getReasonPhrase()))
                .addResponses(OpenApiUtils.ErrorResponseKey.ERROR_404, addApiErrorResponse(HttpStatus.NOT_FOUND.getReasonPhrase()))
                .addResponses(OpenApiUtils.ErrorResponseKey.ERROR_500, addApiErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase()));
    }

    private static ApiResponse addApiErrorResponse(String description) {

        return new ApiResponse()
                .description(description)
                .content(new Content().addMediaType(org.springframework.http.MediaType.APPLICATION_JSON_VALUE,
                        new MediaType().schema(new Schema<>().$ref("#/components/schemas/ErrorDto"))));

    }

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(getInfo())
                .tags(getTags())
                .components(addErrorComponents());
    }

}
