package com.benjamin.parsy.ogs.configuration.openapi;

import com.benjamin.parsy.ogs.configuration.properties.OasInfoProperties;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OASGlobalCustomizer implements OpenApiCustomizer {

    private final OasInfoProperties oasInfoProperties;

    @Override
    public void customise(OpenAPI openApi) {

        openApi.info(new Info()
                .title(oasInfoProperties.getTitle())
                .version(oasInfoProperties.getVersion())
                .description(oasInfoProperties.getDescription())
        );

        List<Server> servers = oasInfoProperties.getServers()
                .values()
                .stream()
                .map(s -> new Server()
                        .url(s.url())
                        .description(s.description())
                )
                .toList();

        openApi.servers(servers);

    }

}
