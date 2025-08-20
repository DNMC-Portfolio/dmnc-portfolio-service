package com.batcoder.portfolio.dnmc_portfolio.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;
import lombok.Setter;

@Configuration
@ConfigurationProperties(prefix = "spring.couchdb")
@Getter
@Setter
public class CouchDbProperties {

    private String url;
    private String username;
    private String password;
    private String db;
    private boolean createDbIfNotExists;
    
}
