package com.shopsphere.common.exception;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

import java.net.URI;
import java.time.Instant;

final class ProblemDetailFactory {

        private ProblemDetailFactory() {
        }

        static ProblemDetail buildProblemDetail(HttpStatus status, String errorCode, String detail,
                                                HttpServletRequest request) {
            ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
            problem.setInstance(URI.create(request.getRequestURI()));
            problem.setProperty("errorCode", errorCode);
            problem.setProperty("timestamp", Instant.now());
            return problem;
        }
    }

