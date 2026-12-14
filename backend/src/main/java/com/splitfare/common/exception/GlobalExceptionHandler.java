package com.splitfare.common.exception;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.splitfare.common.response.ErrorResponse;

import jakarta.servlet.http.HttpServletRequest;

/* Centralized class to handle controller class exceptions,
    such as handling when someone tries to register an existing account
*/

@RestControllerAdvice //makes this a centralized handler for REST controller exceptions
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // 404 Resource not found
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request){
        return buildError(HttpStatus.NOT_FOUND, ex.getMessage(), request.getRequestURI(), Map.of());
    }

    // 409 Resource conflict
    @ExceptionHandler(ResourceConflictException.class)
    public ResponseEntity<ErrorResponse> handleConflict(ResourceConflictException ex, HttpServletRequest request){
        return buildError(HttpStatus.CONFLICT, ex.getMessage(), request.getRequestURI(), Map.of());
    }




    // Reusable method for building error responses
    private ResponseEntity<ErrorResponse> buildError(HttpStatus status, String message, String path, Map<String, String> validationErrors){
        ErrorResponse errorResponse = new ErrorResponse(status.value(), status.getReasonPhrase(), message, path, validationErrors);
        return ResponseEntity.status(status).body(errorResponse);
    }

}
