package com.batcoder.portfolio.dnmc_portfolio.constants;

import java.time.Duration;

public final class RedisConstants {

    public static final String REQUEST_PER_MINUTE = "${rate-limit.requests-per-minute:60}";
    public static final String REQUEST_PER_HOUR = "${rate-limit.requests-per-hour:1000}";
    public static final String WINDOW_SIZE = "${rate-limit.window-size-seconds:60}";
    public static final String BURST_CAPACITY = "${rate-limit.burst-capacity:10}";

    public static final Duration PORTFOLIO_CACHE_DURATION = Duration.ofMinutes(10);
}
