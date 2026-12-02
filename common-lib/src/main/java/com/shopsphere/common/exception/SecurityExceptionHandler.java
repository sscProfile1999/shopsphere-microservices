package com.shopsphere.common.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.shopsphere.common.exception.ProblemDetailFactory.buildProblemDetail;


@Slf4j
@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class SecurityExceptionHandler {

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ProblemDetail> handleAuthenticationFailure(AuthenticationException ex,
                                                                     HttpServletRequest request) {
        log.warn("Authentication failed on {} {}: {}",
            request.getMethod(), request.getRequestURI(), ex.getClass().getSimpleName());

        ProblemDetail problem = buildProblemDetail(HttpStatus.UNAUTHORIZED, "UNAUTHORIZED",
            "Authentication is required to access this resource", request);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(problem);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ProblemDetail> handleAccessDenied(AccessDeniedException ex,
                                                            HttpServletRequest request) {
        log.warn("Access denied on {} {}", request.getMethod(), request.getRequestURI());

        ProblemDetail problem = buildProblemDetail(HttpStatus.FORBIDDEN, "FORBIDDEN",
            "You do not have permission to access this resource", request);
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(problem);
    }
}
