package com.euflausino.securityapi.config.security;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimitFilter extends OncePerRequestFilter {

        private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();

        private Bucket createNewBucket() {
            Bandwidth limit = Bandwidth.builder()
                    .capacity(5)
                    .refillIntervally(5, Duration.ofMinutes(1))
                    .build();

            return Bucket.builder()
                    .addLimit(limit)
                    .build();
        }

        private Bucket resolveBucket(String ip) {
            return buckets.computeIfAbsent(ip, k -> createNewBucket());
        }

        @Override
        protected void doFilterInternal(
                HttpServletRequest request,
                HttpServletResponse response,
                FilterChain filterChain
        ) throws ServletException, IOException {

            String ip = request.getRemoteAddr();
            if (ip == null) {
                ip = request.getRemoteAddr();
            } else {
                ip = ip.split(",")[0];
            }

            Bucket bucket = resolveBucket(ip);

            if (bucket.tryConsume(1)) {
                filterChain.doFilter(request, response);
                response.setHeader("X-Rate-Limit-Limit", "5");
                response.setHeader("X-Rate-Limit-Remaining", String.valueOf(bucket.getAvailableTokens()));
            } else {
                response.setStatus(429);
                response.getWriter().write("Too many requests");
            }
        }

        @Override
        protected boolean shouldNotFilter(HttpServletRequest request) {
            return "OPTIONS".equalsIgnoreCase(request.getMethod());
        }
}
