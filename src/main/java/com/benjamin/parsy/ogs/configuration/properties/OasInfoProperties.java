package com.benjamin.parsy.ogs.configuration.properties;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@ConfigurationProperties(prefix = "oas.info")
@Getter
@RequiredArgsConstructor
public class OasInfoProperties {

    private final String title;
    private final String version;
    private final String description;
    private final Map<String, Server> servers;

    public record Server(String url, String description) {
    }

}
