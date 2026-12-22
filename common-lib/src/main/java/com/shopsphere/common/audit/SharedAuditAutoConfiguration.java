package com.shopsphere.common.audit;

import com.shopsphere.common.context.CurrentRequestContext;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.AuditorAware;

// NOTE: Provides the auditor bean (Razorpay SharedAuditAutoConfiguration, course 4 auditing).
//       Each service that uses JPA turns auditing on in its main class, like Razorpay's services:
//       @EnableJpaAuditing(auditorAwareRef = "currentUserAuditorAware")
@AutoConfiguration
public class SharedAuditAutoConfiguration {

    @Bean("currentUserAuditorAware")
    public AuditorAware<String> currentUserAuditorAware(CurrentRequestContext currentRequestContext) {
        return new CurrentUserAuditorAware(currentRequestContext);
    }
}
