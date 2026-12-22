package com.shopsphere.common.aop;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

// NOTE: Registers the two logging aspects as beans in every service (course 10).
//       An @Aspect class only runs when it is a Spring bean.
@AutoConfiguration
public class SharedLoggingAspectsAutoConfiguration {

    @Bean
    public ExecutionTimeLoggingAspect executionTimeLoggingAspect() {
        return new ExecutionTimeLoggingAspect();
    }

    @Bean
    public ServiceMethodLoggingAspect serviceMethodLoggingAspect() {
        return new ServiceMethodLoggingAspect();
    }
}
