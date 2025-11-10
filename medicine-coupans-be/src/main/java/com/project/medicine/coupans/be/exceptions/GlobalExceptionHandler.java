package com.project.medicine.coupans.be.exceptions;

import com.project.medicine.coupans.be.models.generic.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(RecordNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFound(RecordNotFoundException ex) {
        ApiResponse<Object> response = ApiResponse.failure(null, HttpStatus.NOT_FOUND, ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(RecordAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Object>> handleAlreadyExists(RecordAlreadyExistsException ex) {
        ApiResponse<Object> response = ApiResponse.failure(null, HttpStatus.CONFLICT, ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationErrors(MethodArgumentNotValidException ex, HttpServletRequest request) {
        log.error("Unexpected error at endpoint {}: {}", request.getRequestURI(), ex.getMessage(), ex);
        String firstErrorMessage = ex.getBindingResult().getFieldErrors().stream().map(DefaultMessageSourceResolvable::getDefaultMessage).filter(msg -> msg != null && !msg.isBlank()).findFirst().orElse("Validation failed");

        ApiResponse<Object> response = ApiResponse.failure(null, HttpStatus.BAD_REQUEST, firstErrorMessage);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleOtherExceptions(Exception ex, HttpServletRequest request) {
        log.error("Unexpected error at endpoint {}: {}", request.getRequestURI(), ex.getMessage(), ex);
        ApiResponse<Object> response = ApiResponse.failure(null, HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred.");

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse<Object>> handleUnAuthorizedExceptions(RecordAlreadyExistsException ex) {
        ApiResponse<Object> response = ApiResponse.failure(null, HttpStatus.UNAUTHORIZED, ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Object>> handleIllegalArgumentExceptions(IllegalArgumentException ex, HttpServletRequest request) {
        log.error("Unexpected error at endpoint {}: {}", request.getRequestURI(), ex.getMessage(), ex);
        ApiResponse<Object> response = ApiResponse.failure(null, HttpStatus.BAD_REQUEST, ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(CouponValidityException.class)
    public ResponseEntity<ApiResponse<Object>> handleInactive(CouponValidityException ex) {
        ApiResponse<Object> response = ApiResponse.failure(null, HttpStatus.FORBIDDEN, ex.getMessage());
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }
}
