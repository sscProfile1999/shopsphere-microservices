package com.shopsphere.common.audit;

import com.shopsphere.common.context.CurrentRequestContext;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

// NOTE: Tells JPA auditing WHO made a change (fills createdBy / updatedBy), like Razorpay's AuditorAwareImpl.
//       Outside an HTTP request (Kafka listener, @Scheduled job) the request-scoped context cannot be used,
//       so the call fails and we fall back to "SYSTEM".
@RequiredArgsConstructor
public class CurrentUserAuditorAware implements AuditorAware<String> {

    private static final String SYSTEM_AUDITOR = "SYSTEM";

    private final CurrentRequestContext currentRequestContext;

    @Override
    public Optional<String> getCurrentAuditor() {
        try {
            Long userId = currentRequestContext.getUserId();
            if (userId != null) {
                return Optional.of(userId.toString());
            }
        } catch (Exception ignored) {
            // no active HTTP request
        }
        return Optional.of(SYSTEM_AUDITOR);
    }
}
