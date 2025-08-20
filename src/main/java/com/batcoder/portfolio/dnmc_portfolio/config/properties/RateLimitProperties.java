package com.batcoder.portfolio.dnmc_portfolio.config.properties;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RateLimitProperties {
    private int requestsPerMinute;
    private int requestsPerHour;
    private int windowSizeSeconds;
    private int burstCapacity;
}
