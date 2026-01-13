package com.pakusoft.expensetracker.exception;

import com.pakusoft.expensetracker.dto.ErrorResponse;
import com.pakusoft.expensetracker.dto.FieldError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex,
      HttpServletRequest request) {
    HttpStatus status = HttpStatus.NOT_FOUND;

    return ResponseEntity.status(status)
        .body(ErrorResponse.builder().timestamp(Instant.now()).status(status.value())
            .error(status.getReasonPhrase()).message(ex.getMessage()).path(request.getRequestURI())
            .build());
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex,
      HttpServletRequest request) {
    HttpStatus status = HttpStatus.BAD_REQUEST;

    List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors().stream()
        .map(err -> new FieldError(err.getField(), err.getDefaultMessage())).toList();

    return ResponseEntity.status(status)
        .body(ErrorResponse.builder().timestamp(Instant.now()).status(status.value())
            .error(status.getReasonPhrase()).message("Validation failed")
            .path(request.getRequestURI()).fieldErrors(fieldErrors).build());
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleGeneric(Exception ex, HttpServletRequest request) {
    HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

    return ResponseEntity.status(status)
        .body(ErrorResponse.builder().timestamp(Instant.now()).status(status.value())
            .error(status.getReasonPhrase()).message("Unexpected error occurred")
            .path(request.getRequestURI()).build());
  }
}


