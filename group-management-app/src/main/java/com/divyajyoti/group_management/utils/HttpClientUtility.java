package com.divyajyoti.group_management.utils;

import com.divyajyoti.group_management.rests.exceptions.GenericRestException;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.TimeLimiter;
import io.github.resilience4j.timelimiter.TimeLimiterConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.CompletableFuture;

@Component
@Slf4j
public class HttpClientUtility {

    private final TimeLimiterConfig timeLimiterConfig;

    private final RestTemplate restTemplate;

    @Autowired
    public HttpClientUtility(TimeLimiterConfig timeLimiterConfig, RestTemplate restTemplate){
        this.timeLimiterConfig = timeLimiterConfig;
        this.restTemplate = restTemplate;
    }

    // Generalized method for making any REST call
    @Retry(name = "httpRetry", fallbackMethod = "restHandlerFallback")

    public <T> ResponseEntity<?> restHandler(String url, HttpMethod method,
                                             Object requestBody, Class<T> responseType) {
        log.info("Making HTTP REST call to: {}", url);
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Content-Type", "application/json");
            TimeLimiter timeLimiter = TimeLimiter.of(timeLimiterConfig);
            HttpEntity<Object> entity = new HttpEntity<>(requestBody, headers);
            return timeLimiter.executeFutureSupplier(
                    () -> CompletableFuture.supplyAsync(
                            () -> restTemplate.exchange(url, method, entity, responseType)));
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            // Handle 4xx or 5xx status codes (Client or Server Errors)
            String errorMessage = String.format("HTTP Error: %s - %s for URL: %s. Response: %s", e.getStatusCode(), e.getMessage(), url, e.getResponseBodyAsString());
            log.error(errorMessage, e);
            return new ResponseEntity<>(errorMessage, e.getStatusCode());
        } catch (ResourceAccessException e) {
            // Handle network issues, timeouts, etc.
            String errorMessage = String.format("Network error or timeout occurred while calling URL: %s. Error: %s", url, e.getMessage());
            log.error(errorMessage, e);
            throw new GenericRestException("NETWORK ERROR OR TIMEOUT OCCURRED", HttpStatus.GATEWAY_TIMEOUT);
        } catch (Exception e) {
            // Catch any other general exceptions
            String errorMessage = String.format("An unexpected error occurred while making REST call to URL: %s. Error: %s", url, e.getMessage());
            log.error(errorMessage);
            throw new GenericRestException("UNEXPECTED ERROR OCCURRED", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    private <T> ResponseEntity<?> restHandlerFallback(String url, HttpMethod method,
                                          Object requestBody, Class<T> responseType, Exception e){
        log.error("REST HANDLER FALL BACK METHOD EXECUTED");
        throw new GenericRestException("UNEXPECTED ERROR OCCURRED", HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
