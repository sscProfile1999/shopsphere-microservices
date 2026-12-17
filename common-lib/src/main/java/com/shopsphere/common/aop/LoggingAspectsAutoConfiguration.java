package com.shopsphere.common.aop;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
public class LoggingAspectsAutoConfiguration {

    @Bean
    public ExecutionTimeLoggingAspect executionTimeLoggingAspect() {
        return new ExecutionTimeLoggingAspect();
    }

    @Bean
    public ServiceMethodLoggingAspect serviceMethodLoggingAspect() {
        return new ServiceMethodLoggingAspect();
    }
}
