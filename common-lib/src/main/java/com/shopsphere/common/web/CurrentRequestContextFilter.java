package com.shopsphere.common.web;

import com.shopsphere.common.context.CurrentRequestContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

// NOTE: Runs before every controller. Copies the identity headers set by the gateway
//       into the request-scoped CurrentRequestContext (Razorpay MerchantContextFilter).
@RequiredArgsConstructor
public class CurrentRequestContextFilter extends OncePerRequestFilter {

    public static final String USER_ID_HEADER = "X-User-Id";
    public static final String USER_ROLE_HEADER = "X-User-Role";

    private final CurrentRequestContext currentRequestContext;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String userIdHeader = request.getHeader(USER_ID_HEADER);
        if (userIdHeader != null && !userIdHeader.isBlank()) {
            currentRequestContext.setUserId(Long.valueOf(userIdHeader));
        }

        String userRoleHeader = request.getHeader(USER_ROLE_HEADER);
        if (userRoleHeader != null && !userRoleHeader.isBlank()) {
            currentRequestContext.setUserRole(userRoleHeader);
        }

        filterChain.doFilter(request, response);
    }
}
