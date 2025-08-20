package com.batcoder.portfolio.dnmc_portfolio.annotation;

import com.batcoder.portfolio.dnmc_portfolio.dao.Portfolio;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@ApiResponses(value = {
    @ApiResponse(
        responseCode = "200",
        description = "Portfolio found successfully",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = Portfolio.class)
        )
    ),
    @ApiResponse(
        responseCode = "404",
        description = "Portfolio not found"
    ),
    @ApiResponse(
        responseCode = "429",
        description = "Rate limit exceeded"
    ),
    @ApiResponse(
        responseCode = "500",
        description = "Internal server error"
    )
})
public @interface PortfolioApiResponses {
}
