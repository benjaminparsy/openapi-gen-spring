package com.benjamin.parsy.ogs.configuration.openapi;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class OASGlobalCustomizer implements OpenApiCustomizer {

    @Value("${spring.application.version:unknown}")
    private String appVersion;

    @Value("${spring.application.name:unknown}")
    private String appName;

    @Override
    public void customise(OpenAPI openApi) {
        openApi.info(new Info()
                .title(String.format("%s API", appName))
                .version(appVersion)
                .description(String.format("%s - OpenAPI Specification", appName)));
    }

}
