package com.sf.todo.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Arrays;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private static final List<String> IGNORED_RESOURCE_URL = Arrays.asList(
            "/favicon.ico",
            "/favicon.png"
    );

    private boolean isIgnoreResourcePath(HttpServletRequest request) {
        if(request == null) return false;
        String uri = request.getRequestURI();
        return IGNORED_RESOURCE_URL.stream().anyMatch(uri::endsWith);
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException e) {
        logger.error("Found IllegalArgumentException", e);
        return ResponseEntity.badRequest().body(new ErrorResponse("An exception occurred : " + e.getMessage()));
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentialException(BadRequestException e) {
        logger.error("Found BadCredentialsException", e);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponse("Bad credential Exception : " + e.getMessage()));
    }

    @ExceptionHandler(SecurityException.class)
    public ResponseEntity<ErrorResponse> handleSecurityException(BadRequestException e) {
        logger.error("Found SecurityException", e);
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ErrorResponse("An exception occurred : " + e.getMessage()));
    }
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequestException(Exception e) {
        logger.error("Found BadRequestException", e);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse("Bad Request: " + e.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleAllException(Exception e, HttpServletRequest request) {
        if (isIgnoreResourcePath(request)) {
            logger.debug("Found ignored Exception");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        logger.error("Found Exception", e);
        return ResponseEntity.internalServerError().body(new ErrorResponse("An exception occurred : " + e.getMessage()));
    }

    public record ErrorResponse(String message) {}
}