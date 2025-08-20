package com.batcoder.portfolio.dnmc_portfolio.service.common;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

import reactor.core.publisher.Mono;

@Service
public class CacheService {

    private final ObjectMapper objectMapper;

    private final ReactiveRedisTemplate<String, Object> redisTemplate;

    @Autowired
    public CacheService(ReactiveRedisTemplate<String, Object> redisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    public <T> Mono<T> get(String key, Class<T> type) {

        return redisTemplate.opsForValue()
            .get(key)
            .doOnNext(data -> {
                System.out.println("Cache hit for key: " + key);
                System.out.println("Raw type from redis: " + (data != null ? data.getClass().getName() : "null"));
            })
            .switchIfEmpty(Mono.defer(() -> {
                System.out.println("Cache miss for key: " + key);
                return Mono.empty();
            }))
            .flatMap(data -> {
                try {
                    // If type is String and data is String, shortcut
                    if (type == String.class && data instanceof String str) {
                        return Mono.just(type.cast(str));
                    }
                    // Convert using Jackson for objects
                    T value = objectMapper.convertValue(data, type);
                    return Mono.just(value);
                } catch (IllegalArgumentException e) {
                    System.out.println("Deserialization failed for key " + key + ": " + e.getMessage());
                    return Mono.empty();
                }
            })
            .onErrorResume(e -> {
                System.out.println("Redis error for key " + key + ": " + e.getMessage());
                return Mono.empty();
            });
    }

    public <T> void putAsync(String key, T value, Duration ttl) {
        redisTemplate.opsForValue()
                .set(key, value, ttl)
                .subscribe(); // fire-and-forget
    }

    public Mono<Boolean> evict(String key) {
        return redisTemplate.delete(key).map(count -> count > 0);
    }

    public Mono<Long> incr(String key){
        return redisTemplate.opsForValue()
                .increment(key)
                .onErrorResume(e -> Mono.empty());
    }

    public Mono<Boolean> expire(String key, Duration window) {
        return redisTemplate.expire(key, window);
    }
}
