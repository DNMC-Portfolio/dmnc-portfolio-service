package com.batcoder.portfolio.dnmc_portfolio.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batcoder.portfolio.dnmc_portfolio.constants.RedisConstants;
import com.batcoder.portfolio.dnmc_portfolio.dao.Portfolio;
import com.batcoder.portfolio.dnmc_portfolio.repository.CouchDbPortfolioRepository;
import com.batcoder.portfolio.dnmc_portfolio.service.common.CacheService;

import reactor.core.publisher.Mono;

@Service
public class PortfolioService {

    private static final Logger LOG = LoggerFactory.getLogger(PortfolioService.class);

    @Autowired
    private CouchDbPortfolioRepository couchDbPortfolioRepository;

    @Autowired
    private CacheService cacheService;

    private static final String CACHE_PREFIX = "portfolio:";

    public Mono<Portfolio> getById(String id) {
        return couchDbPortfolioRepository.getDocumentById(id);
    }

    public Mono<Portfolio> getByUserId(String userId) {
        String cacheKey = CACHE_PREFIX + userId;

        Mono<Portfolio> cachedData = cacheService.get(cacheKey, Portfolio.class).flatMap(Mono::just);
        return cachedData
                .switchIfEmpty(
                    Mono.defer(() -> 
                        couchDbPortfolioRepository.getDocumentByUserId(userId)
                            .flatMap(portfolioData -> 
                                Mono.fromRunnable(() -> 
                                    cacheService.putAsync(cacheKey, portfolioData, RedisConstants.PORTFOLIO_CACHE_DURATION)
                                ).thenReturn(portfolioData)
                            )
                            .doOnSuccess(p -> LOG.info("Saved portfolio to cache for key={}", cacheKey)
                        )
                    )
                );
    }
}
