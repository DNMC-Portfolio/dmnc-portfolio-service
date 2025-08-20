package com.batcoder.portfolio.dnmc_portfolio.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.connection.ReactiveRedisConnectionFactory;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import com.batcoder.portfolio.dnmc_portfolio.config.properties.RateLimitProperties;
import com.batcoder.portfolio.dnmc_portfolio.constants.RedisConstants;
import com.fasterxml.jackson.databind.ObjectMapper;

@Configuration
public class RedisConfig {

    @Value(RedisConstants.REQUEST_PER_MINUTE)
    private int requestsPerMinute;

    @Value(RedisConstants.REQUEST_PER_HOUR)
    private int requestsPerHour;

    @Value(RedisConstants.WINDOW_SIZE)
    private int windowSizeSeconds;

    @Value(RedisConstants.BURST_CAPACITY)
    private int burstCapacity;

    @Bean
    @Primary
    public ReactiveRedisTemplate<String, Object> genericRedisTemplate(
            ReactiveRedisConnectionFactory connectionFactory,
            ObjectMapper objectMapper) {

        RedisSerializer<String> keySerializer = new StringRedisSerializer();
        RedisSerializer<Object> valueSerializer = new GenericJackson2JsonRedisSerializer();

        RedisSerializationContext<String, Object> context = RedisSerializationContext
                .<String, Object>newSerializationContext(keySerializer)
                .value(valueSerializer)
                .hashKey(keySerializer)
                .hashValue(valueSerializer)
                .build();

        return new ReactiveRedisTemplate<>(connectionFactory, context);
    }

    @Bean
    public RateLimitProperties rateLimitProperties() {
        return RateLimitProperties.builder()
                .requestsPerMinute(requestsPerMinute)
                .requestsPerHour(requestsPerHour)
                .windowSizeSeconds(windowSizeSeconds)
                .burstCapacity(burstCapacity)
                .build();
    }
}
