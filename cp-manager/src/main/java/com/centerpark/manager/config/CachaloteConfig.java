package com.centerpark.manager.config; import com.cachalote.agent.filter.CachaloteFilter; import org.springframework.beans.factory.annotation.Value; import org.springframework.boot.web.servlet.FilterRegistrationBean; import org.springframework.context.annotation.*; import org.springframework.core.Ordered;
@Configuration public class CachaloteConfig {
    @Value("${cachalote.server-url:http://191.252.182.109:8090}") private String u;
    @Value("${cachalote.service-name:cp-manager}") private String s;
    @Value("${cachalote.api-key:}") private String k;
    @Bean public CachaloteFilter f() { return new CachaloteFilter(s, k, u); }
    @Bean public FilterRegistrationBean<CachaloteFilter> r(CachaloteFilter f) { var r = new FilterRegistrationBean<CachaloteFilter>(); r.setFilter(f); r.addUrlPatterns("/*"); r.setOrder(Ordered.HIGHEST_PRECEDENCE+1); return r; }
}
