package com.batcoder.portfolio.dnmc_portfolio.dto.couchdb;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Getter;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class CouchDbWriteResponse {
    private String id;
    private String rev; 
    private boolean ok;
}
