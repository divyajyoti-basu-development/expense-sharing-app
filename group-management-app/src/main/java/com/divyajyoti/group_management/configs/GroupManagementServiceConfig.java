package com.divyajyoti.group_management.configs;

import io.github.resilience4j.timelimiter.TimeLimiterConfig;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@Configuration(proxyBeanMethods = false)
public class GroupManagementServiceConfig {

    @Value("${groupManagementApp.outboundCalls.timeOutDuration}")
    private Integer timeOutDuration;

    @Bean
    @LoadBalanced
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder.build();
        //return new RestTemplate();
    }

    @Bean
    public TimeLimiterConfig timeLimiterConfig(){
        return TimeLimiterConfig.custom()
                .timeoutDuration(Duration.ofSeconds(timeOutDuration))
                .cancelRunningFuture(true)
                .build();
    }

}
