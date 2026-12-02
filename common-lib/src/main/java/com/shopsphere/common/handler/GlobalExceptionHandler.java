package com.shopsphere.common.handler;

import com.shopsphere.common.exception.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.net.URI;
import java.time.Instant;
import java.util.List;
import java.util.Objects;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler{

    private ProblemDetail buildProblemDetail(HttpStatus status, String errorCode, String detail,
                                             HttpServletRequest request) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setInstance(URI.create(request.getRequestURI()));
        problem.setProperty("errorCode", errorCode);
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleResourceNotFoundException(ResourceNotFoundException ex, HttpServletRequest request) {

        log.warn("Resource not found on {} {}: {}",
            request.getMethod(),request.getRequestURI(), ex.getMessage());

        ProblemDetail problem = buildProblemDetail(HttpStatus.NOT_FOUND, ex.getMessage(), ex.getMessage(), request);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problem);
    }

    @ExceptionHandler(BusinessRuleViolationException.class)
    public ResponseEntity<ProblemDetail> handleBusinessRuleViolationException(BusinessRuleViolationException ex, HttpServletRequest request) {

        log.warn("Business rule violated on {} {}: {}",
            request.getMethod(),request.getRequestURI(), ex.getMessage());

        ProblemDetail problem = buildProblemDetail(HttpStatus.BAD_REQUEST, ex.getMessage(), ex.getMessage(), request);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problem);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ProblemDetail> handleDuplicateResource(DuplicateResourceException ex,
                                                                 HttpServletRequest request) {
        log.warn("Resource already exists on {} {}: {} - {}",
            request.getMethod(), request.getRequestURI(), ex.getErrorCode(), ex.getMessage());

        ProblemDetail problem = buildProblemDetail(HttpStatus.CONFLICT, ex.getErrorCode(),
            ex.getMessage(), request);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(problem);
    }

    @ExceptionHandler(IdempotencyConflictException.class)
    public ResponseEntity<ProblemDetail> handleIdempotencyConflict(IdempotencyConflictException ex,
                                                                   HttpServletRequest request) {
        log.warn("Idempotency conflict on {} {}: idempotencyKey={}",
            request.getMethod(), request.getRequestURI(), ex.getIdempotencyKey());

        ProblemDetail problem = buildProblemDetail(HttpStatus.CONFLICT, ex.getErrorCode(),
            ex.getMessage(), request);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(problem);
    }

    @ExceptionHandler(InvalidStateTransitionException.class)
    public ResponseEntity<ProblemDetail> handleInvalidStateTransition(InvalidStateTransitionException ex,
                                                                      HttpServletRequest request) {
        log.warn("Invalid state transition on {} {}: state={}, event={}",
            request.getMethod(), request.getRequestURI(), ex.getCurrentState(), ex.getEvent());

        ProblemDetail problem = buildProblemDetail(HttpStatus.CONFLICT, ex.getErrorCode(),
            ex.getMessage(), request);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(problem);
    }

    @ExceptionHandler(RateLimitExceededException.class)
    public ResponseEntity<ProblemDetail> handleRateLimitExceeded(RateLimitExceededException ex,
                                                                 HttpServletRequest request) {
        log.warn("Rate limit exceeded on {} {}: limit={}, retryAfterSeconds={}",
            request.getMethod(), request.getRequestURI(), ex.getLimit(), ex.getRetryAfterSeconds());

        ProblemDetail problem = buildProblemDetail(HttpStatus.TOO_MANY_REQUESTS, ex.getErrorCode(),
            ex.getMessage(), request);
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
            .header(HttpHeaders.RETRY_AFTER, String.valueOf(ex.getRetryAfterSeconds()))
            .header("X-RateLimit-Limit", String.valueOf(ex.getLimit()))
            .header("X-RateLimit-Remaining", "0")
            .header("X-RateLimit-Reset", String.valueOf(ex.getResetEpochSeconds()))
            .body(problem);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleRequestBodyValidation(MethodArgumentNotValidException ex,
                                                                     HttpServletRequest request) {
        List<FieldViolation> fieldErrors = ex.getBindingResult().getFieldErrors().stream()
            .map(fieldError -> new FieldViolation(fieldError.getField(),
                Objects.requireNonNullElse(fieldError.getDefaultMessage(), "is invalid")))
            .toList();

        log.warn("Request body validation failed on {} {}: {} field error(s)",
            request.getMethod(), request.getRequestURI(), fieldErrors.size());

        ProblemDetail problem = buildProblemDetail(HttpStatus.BAD_REQUEST, "VALIDATION_FAILED",
            "Request validation failed", request);
        problem.setProperty("fieldErrors", fieldErrors);
        return ResponseEntity.badRequest().body(problem);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ProblemDetail> handleUnreadableRequestBody(HttpMessageNotReadableException ex,
                                                                     HttpServletRequest request) {
        log.warn("Unreadable request body on {} {}", request.getMethod(), request.getRequestURI());

        ProblemDetail problem = buildProblemDetail(HttpStatus.BAD_REQUEST, "MALFORMED_REQUEST_BODY",
            "Request body is missing or could not be parsed", request);
        return ResponseEntity.badRequest().body(problem);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ProblemDetail> handleParameterTypeMismatch(MethodArgumentTypeMismatchException ex,
                                                                     HttpServletRequest request) {
        log.warn("Invalid parameter on {} {}: parameter={}",
            request.getMethod(), request.getRequestURI(), ex.getName());

        ProblemDetail problem = buildProblemDetail(HttpStatus.BAD_REQUEST, "INVALID_PARAMETER",
            "Parameter '" + ex.getName() + "' has an invalid value", request);
        return ResponseEntity.badRequest().body(problem);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleUnexpectedException(Exception ex, HttpServletRequest request) {
        if (ex instanceof ErrorResponse errorResponse) {
            HttpStatus status = Objects.requireNonNullElse(
                HttpStatus.resolve(errorResponse.getStatusCode().value()), HttpStatus.INTERNAL_SERVER_ERROR);
            String detail = Objects.requireNonNullElse(errorResponse.getBody().getDetail(),
                status.getReasonPhrase());

            log.warn("Request failed on {} {}: status={}, exception={}",
                request.getMethod(), request.getRequestURI(), status.value(), ex.getClass().getSimpleName());

            ProblemDetail problem = buildProblemDetail(status, status.name(), detail, request);
            return ResponseEntity.status(status).headers(errorResponse.getHeaders()).body(problem);
        }

        log.error("Unhandled exception on {} {}", request.getMethod(), request.getRequestURI(), ex);

        ProblemDetail problem = buildProblemDetail(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR",
            "An unexpected error occurred", request);
        return ResponseEntity.internalServerError().body(problem);
    }
}
