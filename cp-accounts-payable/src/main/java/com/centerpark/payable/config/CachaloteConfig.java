package com.centerpark.payable.config; import com.cachalote.agent.filter.CachaloteFilter; import org.springframework.beans.factory.annotation.Value; import org.springframework.boot.web.servlet.FilterRegistrationBean; import org.springframework.context.annotation.*; import org.springframework.core.Ordered;
@Configuration public class CachaloteConfig {
    @Value("${cachalote.server-url:http://191.252.182.109:8090}") private String serverUrl;
    @Value("${cachalote.service-name:cp-accounts-payable}") private String serviceName;
    @Value("${cachalote.api-key:}") private String apiKey;
    @Bean public CachaloteFilter cachaloteFilter() { return new CachaloteFilter(serviceName, apiKey, serverUrl); }
    @Bean public FilterRegistrationBean<CachaloteFilter> reg(CachaloteFilter f) {
        var r = new FilterRegistrationBean<CachaloteFilter>(); r.setFilter(f); r.addUrlPatterns("/*"); r.setOrder(Ordered.HIGHEST_PRECEDENCE + 1); return r; }
}
