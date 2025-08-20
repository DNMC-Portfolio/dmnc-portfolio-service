package com.batcoder.portfolio.dnmc_portfolio.repository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Repository;
import org.springframework.web.reactive.function.client.WebClient;

import com.batcoder.portfolio.dnmc_portfolio.constants.DBConstants;
import com.batcoder.portfolio.dnmc_portfolio.dao.Portfolio;
import com.batcoder.portfolio.dnmc_portfolio.dto.couchdb.FindResponse;
import com.batcoder.portfolio.dnmc_portfolio.util.CouchDbUtil;

import io.github.resilience4j.retry.annotation.Retry;
import reactor.core.publisher.Mono;

@Repository
@Retry(name = DBConstants.RETRY_KEY)
public class CouchDbPortfolioRepository {

    private static final Logger LOG = LoggerFactory.getLogger(CouchDbPortfolioRepository.class);

    @Autowired
    private WebClient couchDbWebClient;

    public Mono<Portfolio> getDocumentById(String id) {
        return couchDbWebClient.get()
                .uri("/{id}", id)
                .retrieve()
                .bodyToMono(Portfolio.class);
    }

    public Mono<Portfolio> getDocumentByUserId(String userId) {
        String mangoQuery = CouchDbUtil.buildMangoQuery("user_id", userId, 1);
        LOG.info("Query for findByUserId {}", mangoQuery);

        return couchDbWebClient.post()
                .uri("/_find")
                .bodyValue(mangoQuery)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<FindResponse<Portfolio>>() {})
                .flatMap(r -> (r.getDocs() == null || r.getDocs().isEmpty()) ? 
                    Mono.empty() : Mono.just(r.getDocs().get(0))
                );
    }
}
