package com.employeeSystem.EmployeeManagementApplication.exception;

import com.employeeSystem.EmployeeManagementApplication.dto.CommonResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CommonResponse<Map<String, String>>> handleValidationExceptions(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
        CommonResponse<Map<String, String>> commonResponse = new CommonResponse<>(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                false,
                "Validation failed",
                errors);
        return new ResponseEntity<>(commonResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<CommonResponse<String>> handleEnumError(
            HttpMessageNotReadableException ex) {
        String message = "Invalid request value";
        //too gen
        if (ex.getCause() != null && ex.getCause().getMessage().contains("Role")) {
            message = "Invalid role. Allowed values: ADMIN, USER, MANAGER, HR";
        }

        CommonResponse<String> response = new CommonResponse<>(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                false,
                message,
                null);

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EmailAlreadyExists.class)
    public ResponseEntity<CommonResponse<String>> handleEmailAlreadyExists(
            EmailAlreadyExists ex) {
        return new ResponseEntity<>(
                new CommonResponse<>(
                        LocalDateTime.now(),
                        HttpStatus.CONFLICT.value(),
                        false,
                        ex.getMessage(),
                        null),
                HttpStatus.CONFLICT);
    }

    @ExceptionHandler(IncorrectPassword.class)
    public ResponseEntity<CommonResponse<String>> handleIncorrectPassword(
            IncorrectPassword ex) {
        return new ResponseEntity<>(
                new CommonResponse<>(
                        LocalDateTime.now(),
                        HttpStatus.BAD_REQUEST.value(),
                        false,
                        ex.getMessage(),
                        null),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UsernameAlreadyExists.class)
    public ResponseEntity<CommonResponse<String>> handleUsernameAlreadyExists(
            UsernameAlreadyExists ex) {
        return new ResponseEntity<>(
                new CommonResponse<>(
                        LocalDateTime.now(),
                        HttpStatus.CONFLICT.value(),
                        false,
                        ex.getMessage(),
                        null),
                HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ValidationError.class)
    public ResponseEntity<CommonResponse<String>> handleValidationError(
            ValidationError ex) {
        return new ResponseEntity<>(
                new CommonResponse<>(
                        LocalDateTime.now(),
                        HttpStatus.BAD_REQUEST.value(),
                        false,
                        ex.getMessage(),
                        null),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InternalServerError.class)
    public ResponseEntity<CommonResponse<String>> handleInternalServerError(
            InternalServerError ex) {
        return new ResponseEntity<>(
                new CommonResponse<>(
                        LocalDateTime.now(),
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        false,
                        "Something went wrong",
                        null),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<CommonResponse<String>> handleResourceNotFound(
            ResourceNotFound ex) {
        return new ResponseEntity<>(
                new CommonResponse<>(
                        LocalDateTime.now(),
                        HttpStatus.NOT_FOUND.value(),
                        false,
                        ex.getMessage(),
                        null),
                HttpStatus.NOT_FOUND);
    }
}
