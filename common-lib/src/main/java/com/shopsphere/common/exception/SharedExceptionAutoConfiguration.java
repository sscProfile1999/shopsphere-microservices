package com.shopsphere.common.exception;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// NOTE: Registers the exception handlers in every service that adds common-lib
//       (Razorpay SharedExceptionAutoConfiguration). Services live in other packages
//       (e.g. com.shopsphere.user), so component scanning would never find these classes.
@AutoConfiguration
public class SharedExceptionAutoConfiguration {

    @Bean
    public GlobalExceptionHandler globalExceptionHandler() {
        return new GlobalExceptionHandler();
    }

    // NOTE: Only in services that have both Spring Security and jjwt on the classpath.
    //       It sits in a nested class (Spring Boot's recommended way) so that services without
    //       those libraries never load SecurityExceptionHandler at all.
    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(name = {
            "org.springframework.security.access.AccessDeniedException",
            "io.jsonwebtoken.JwtException"
    })
    static class SecurityExceptionHandlerConfiguration {

        @Bean
        public SecurityExceptionHandler securityExceptionHandler() {
            return new SecurityExceptionHandler();
        }
    }
}
