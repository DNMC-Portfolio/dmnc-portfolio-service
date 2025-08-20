package com.batcoder.portfolio.dnmc_portfolio.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.batcoder.portfolio.dnmc_portfolio.annotation.RateLimit;
import com.batcoder.portfolio.dnmc_portfolio.service.common.RateLimitService;

import reactor.core.publisher.Mono;

import java.lang.reflect.Method;

@Aspect
@Component
public class RateLimitAspect {

    private final RateLimitService rateLimitService;

    public RateLimitAspect(RateLimitService rateLimitService) {
        this.rateLimitService = rateLimitService;
    }

    @Around("@within(rateLimit) || @annotation(rateLimit)")
    public Object applyRateLimit(ProceedingJoinPoint pjp, RateLimit rateLimit) throws Throwable {
        MethodSignature signature = (MethodSignature) pjp.getSignature();
        Method method = signature.getMethod();

        // Method-level annotation takes precedence over class-level
        RateLimit effectiveLimit = method.getAnnotation(RateLimit.class);
        if (effectiveLimit == null) {
            effectiveLimit = pjp.getTarget().getClass().getAnnotation(RateLimit.class);
        }

        int rpm = effectiveLimit.requestsPerMinute();
        int rph = effectiveLimit.requestsPerHour();
        String key = effectiveLimit.key().isEmpty()
                ? pjp.getTarget().getClass().getSimpleName() + ":" + method.getName()
                : effectiveLimit.key();

        // Check rate limit using reactive pipeline
        Mono<Boolean> allowedMono = rateLimitService.isAllowed(key, rpm, rph);

        return allowedMono.flatMap(allowed -> {
            if (allowed) {
                try {
                    Object result = pjp.proceed();  // continue method execution
                    if (result instanceof Mono) {
                        return (Mono<?>) result;
                    } else {
                        return Mono.justOrEmpty(result);
                    }
                } catch (Throwable ex) {
                    return Mono.error(ex);
                }
            } else {
                return Mono.error(new ResponseStatusException(
                        HttpStatus.TOO_MANY_REQUESTS,
                        "Rate limit exceeded: " + rpm + " per minute / " + rph + " per hour"
                ));
            }
        });
    }
}
