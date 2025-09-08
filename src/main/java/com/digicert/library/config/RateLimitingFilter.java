package com.digicert.library.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Basic rate limiting filter
 * 
 * Implements simple rate limiting to prevent abuse
 */
@Component
@Order(2)
public class RateLimitingFilter implements Filter {
    
    private static final Logger logger = LoggerFactory.getLogger(RateLimitingFilter.class);
    private final ConcurrentHashMap<String, AtomicInteger> requestCounts = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> lastResetTime = new ConcurrentHashMap<>();
    
    // Rate limit: 100 requests per minute per IP
    private static final int MAX_REQUESTS = 100;
    private static final long TIME_WINDOW = 60 * 1000; // 1 minute
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        String clientIp = getClientIpAddress(httpRequest);
        String requestUri = httpRequest.getRequestURI();
        long currentTime = System.currentTimeMillis();
        
        logger.debug("RateLimitingFilter - Processing request from IP: {} to URI: {}", clientIp, requestUri);
        
        // Reset counter if time window has passed
        if (shouldResetCounter(clientIp, currentTime)) {
            requestCounts.put(clientIp, new AtomicInteger(0));
            lastResetTime.put(clientIp, currentTime);
            logger.debug("RateLimitingFilter - Reset counter for IP: {}", clientIp);
        }
        
        // Check rate limit
        AtomicInteger count = requestCounts.computeIfAbsent(clientIp, k -> new AtomicInteger(0));
        int currentCount = count.incrementAndGet();
        
        logger.debug("RateLimitingFilter - IP: {} has made {} requests in current window", clientIp, currentCount);
        
        if (currentCount > MAX_REQUESTS) {
            logger.warn("RateLimitingFilter - Rate limit exceeded for IP: {} ({} requests)", clientIp, currentCount);
            httpResponse.setStatus(429);
            httpResponse.getWriter().write("{\"error\":\"Rate limit exceeded. Please try again later.\"}");
            httpResponse.setContentType("application/json");
            return;
        }
        
        // Continue with the request
        chain.doFilter(request, response);
    }
    
    private boolean shouldResetCounter(String clientIp, long currentTime) {
        Long lastReset = lastResetTime.get(clientIp);
        return lastReset == null || (currentTime - lastReset) > TIME_WINDOW;
    }
    
    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}


