package com.batcoder.portfolio.dnmc_portfolio.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

import com.batcoder.portfolio.dnmc_portfolio.config.properties.CouchDbProperties;

import org.springframework.http.MediaType;

@Configuration
public class CouchDbConfig {

    private final CouchDbProperties couchDbProperties;

    public CouchDbConfig(CouchDbProperties couchDbProperties) {
        this.couchDbProperties = couchDbProperties;
    }

    @Bean
    public WebClient couchDbWebClient(WebClient.Builder webClientBuilder) {
        return webClientBuilder
                .baseUrl(couchDbProperties.getUrl() + "/" + couchDbProperties.getDb())
                .defaultHeaders(headers -> {
                    headers.setBasicAuth(couchDbProperties.getUsername(), couchDbProperties.getPassword());
                    headers.setContentType(MediaType.APPLICATION_JSON);
                })
                .build();
    }
}
