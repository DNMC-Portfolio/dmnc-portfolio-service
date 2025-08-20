package com.batcoder.portfolio.dnmc_portfolio.dto.couchdb;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Getter;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class FindResponse<T> {

    private String bookmark;
    private List<T> docs;
}
