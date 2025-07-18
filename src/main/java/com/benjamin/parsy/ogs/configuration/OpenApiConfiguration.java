package com.benjamin.parsy.ogs.configuration;

import com.benjamin.parsy.ogs.utils.TagUtils;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfiguration {

    private static final String APP_NAME = "OGS BE";

    private final String appVersion;

    public OpenApiConfiguration(@Value("${spring.application.version}") String appVersion) {
        this.appVersion = appVersion;
    }

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(getInfo())
                .tags(getTags());
    }

    private Info getInfo() {

        return new Info()
                .title(String.format("%s API", APP_NAME))
                .version(appVersion)
                .description(String.format("%s - API Swagger documentation", APP_NAME));
    }

    private List<Tag> getTags() {

        return TagUtils.getTags().stream()
                .map(tag -> new Tag()
                        .name(tag)
                        .description(String.format("%s operations", tag))
                )
                .toList();
    }

}
