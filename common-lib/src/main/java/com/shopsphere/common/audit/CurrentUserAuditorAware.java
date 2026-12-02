package com.shopsphere.common.audit;
import org.springframework.data.domain.AuditorAware;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import java.util.Optional;

public class CurrentUserAuditorAware implements AuditorAware<String> {

    private static final String USER_ID_HEADER = "X-User-Id";
    private static final String SYSTEM_AUDITOR = "SYSTEM";

    @Override
    public Optional<String> getCurrentAuditor() {
        if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attributes) {
            String userId = attributes.getRequest().getHeader(USER_ID_HEADER);
            if (userId != null && !userId.isBlank()) {
                return Optional.of(userId);
            }
        }
        return Optional.of(SYSTEM_AUDITOR);
    }
}
