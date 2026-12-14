package com.shopsphere.common.context;

import jakarta.servlet.Filter;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.core.Ordered;
import org.springframework.web.context.annotation.RequestScope;
import org.springframework.web.filter.RequestContextFilter;

// NOTE: Registers the request-scoped context and the two filters, in this order
//       (same as Razorpay's SharedWebFilterAutoConfiguration):
//       1. RequestContextFilter   - makes request scope work for every filter after it
//       2. CurrentRequestContextFilter - fills the context from the gateway's headers
@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class RequestContextAutoConfiguration {

    @Bean
    @RequestScope(proxyMode = ScopedProxyMode.TARGET_CLASS)
    public CurrentRequestContext currentRequestContext() {
        return new CurrentRequestContext();
    }

    @Bean
    public FilterRegistrationBean<Filter> requestContextFilterRegistration() {
        FilterRegistrationBean<Filter> registration = new FilterRegistrationBean<>(new RequestContextFilter());
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE);
        registration.addUrlPatterns("/*");
        return registration;
    }

    @Bean
    @ConditionalOnProperty(name = "app.security.trust-inbound-headers", havingValue = "true", matchIfMissing = true)
    public FilterRegistrationBean<Filter> currentRequestContextFilterRegistration(
            CurrentRequestContext currentRequestContext) {
        FilterRegistrationBean<Filter> registration =
            new FilterRegistrationBean<>(new CurrentRequestContextFilter(currentRequestContext));
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE + 1);
        registration.addUrlPatterns("/*");
        return registration;
    }
}
