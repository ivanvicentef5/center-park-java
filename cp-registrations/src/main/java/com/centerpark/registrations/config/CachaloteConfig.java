package com.centerpark.registrations.config;

import com.cachalote.agent.filter.CachaloteFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

@Configuration
public class CachaloteConfig {

    @Value("${cachalote.server-url:http://localhost:8090}")
    private String serverUrl;

    @Value("${cachalote.service-name:cp-registrations}")
    private String serviceName;

    @Value("${cachalote.api-key:cachalote-dev-key}")
    private String apiKey;

    @Bean
    public CachaloteFilter cachaloteFilter() {
        return new CachaloteFilter(serviceName, apiKey, serverUrl);
    }

    @Bean
    public FilterRegistrationBean<CachaloteFilter> cachaloteFilterRegistration(CachaloteFilter filter) {
        FilterRegistrationBean<CachaloteFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(filter);
        registration.addUrlPatterns("/*");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE + 1);
        return registration;
    }
}
