package com.batcoder.portfolio.dnmc_portfolio.controller.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.batcoder.portfolio.dnmc_portfolio.annotation.RateLimit;
import com.batcoder.portfolio.dnmc_portfolio.annotation.PortfolioApiResponses;
import com.batcoder.portfolio.dnmc_portfolio.dao.Portfolio;
import com.batcoder.portfolio.dnmc_portfolio.service.PortfolioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

import static com.batcoder.portfolio.dnmc_portfolio.constants.APIConstants.BASE_API_PATH;
import static com.batcoder.portfolio.dnmc_portfolio.constants.APIConstants.BASE_API_VERSION;
import static com.batcoder.portfolio.dnmc_portfolio.constants.APIConstants.PORTFOLIO_PATH;
import static com.batcoder.portfolio.dnmc_portfolio.constants.APIConstants.GET_PORTFOLIO_BY_ID;

@RestController
@RequestMapping(BASE_API_PATH + BASE_API_VERSION + PORTFOLIO_PATH)
@RateLimit(requestsPerMinute = 2, requestsPerHour = 50)
@Tag(name = "Portfolio Management", description = "APIs for viewing portfolio data")
public class PortfolioController {

    private static final Logger LOG = LoggerFactory.getLogger(PortfolioController.class);

    @Autowired
    private PortfolioService portfolioService;

    @GetMapping(GET_PORTFOLIO_BY_ID)
    @Operation(
        summary = "Get Portfolio by ID",
        description = "Retrieves a portfolio document by its unique identifier"
    )
    @PortfolioApiResponses
    public Mono<Portfolio> getPortfolioById(
        @Parameter(description = "Unique identifier of the portfolio", required = true, example = "d2617256dce4f2c463cad62430001817")
        @PathVariable String id
    ) {
        return portfolioService.getById(id);
    }

    @GetMapping
    @Operation(
        summary = "Get Portfolio by User ID",
        description = "Retrieves a portfolio document by user identifier using Mango query"
    )
    @PortfolioApiResponses
    public Mono<Portfolio> getPortfolioByUserId(
        @Parameter(description = "User identifier to search for portfolio", required = true, example = "rohit_hegde")
        @RequestParam String userId
    ) {
        
        long startTime = System.currentTimeMillis();
        String methodName = "getPortfolioByUserId";
        LOG.info("Entering {} with userId: {}", methodName, userId);

        return portfolioService.getByUserId(userId)
            .doOnTerminate(() -> {
                long endTime = System.currentTimeMillis();
                System.out.println("Exiting " + methodName + " for userId: " + userId + ". Time taken: " + (endTime - startTime) + " ms");
            });
    }
}
