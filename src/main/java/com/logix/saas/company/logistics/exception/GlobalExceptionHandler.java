package com.logix.saas.company.logistics.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);


    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleRootException(Exception ex, HttpServletRequest request) {
        // Securely log the actual stack trace internally for debugging
        logger.error("PRODUCTION ROOT ERROR OCCURRED: URI={}, Message={}", request.getRequestURI(), ex.getMessage(), ex);

        // Return an obfuscated, clean response payload to the outer client
        Map<String, Object> errorPayload = Map.of(
                "timestamp", Instant.now().toString(),
                "status", HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "error", "Internal Server Error",
                "message", "An unexpected operational error occurred. Please contact dispatch support.",
                "path", request.getRequestURI()
        );

        return new ResponseEntity<>(errorPayload, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, Object>> handleTenantContextException(IllegalStateException ex, HttpServletRequest request) {
        logger.warn("Context validation warning: {}", ex.getMessage());

        Map<String, Object> errorPayload = Map.of(
                "timestamp", Instant.now().toString(),
                "status", HttpStatus.BAD_REQUEST.value(),
                "error", "Bad Request",
                "message", ex.getMessage(),
                "path", request.getRequestURI()
        );

        return new ResponseEntity<>(errorPayload, HttpStatus.BAD_REQUEST);
    }
}
