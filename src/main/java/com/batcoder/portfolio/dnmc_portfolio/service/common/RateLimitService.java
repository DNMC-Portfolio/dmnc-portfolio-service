package com.batcoder.portfolio.dnmc_portfolio.service.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batcoder.portfolio.dnmc_portfolio.config.properties.RateLimitProperties;

import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.Instant;

@Service
public class RateLimitService {

    @Autowired
    private RateLimitProperties rateLimitProperties;

    @Autowired
    private CacheService cacheService;

    public Mono<Boolean> isAllowed(String key) {
        return isAllowed(key, rateLimitProperties.getRequestsPerMinute(), rateLimitProperties.getRequestsPerHour());
    }

    public Mono<Boolean> isAllowed(String key, int requestsPerMinute, int requestsPerHour) {

        String minuteKey = "rate_limit:minute:" + key;
        String hourKey = "rate_limit:hour:" + key + ":" + getCurrentHour();

        return Mono.zip(
                checkLimit(minuteKey, requestsPerMinute, Duration.ofMinutes(1)),
                checkLimit(hourKey, requestsPerHour, Duration.ofHours(1))
        ).map(results -> results.getT1() && results.getT2());
    }

    private Mono<Boolean> checkLimit(String key, int limit, Duration window) {
        return cacheService.incr(key)
                .flatMap((Long count) -> {
                    if (count == 1) {
                        // First request, set expiration
                        return cacheService.expire(key, window)
                                .thenReturn(true);
                    }
                    return Mono.just(count <= limit);
                })
                .onErrorResume(e -> {
                    // fallback: if Redis fails, fail open (or closed, depending on your product choice)
                    return Mono.just(true);
                });
    }

    private String getCurrentMinute() {
        long epochMinute = Instant.now().getEpochSecond() / 60;
        return String.valueOf(epochMinute);
    }

    private String getCurrentHour() {
        long epochHour = Instant.now().getEpochSecond() / 3600;
        return String.valueOf(epochHour);
    }
}
