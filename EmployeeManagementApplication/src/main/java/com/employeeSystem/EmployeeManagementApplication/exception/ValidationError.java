package com.employeeSystem.EmployeeManagementApplication.exception;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ValidationError extends RuntimeException {
    public ValidationError(String string) {
        super(
                "Bad Request! Please check your details and try again"
        );
    }
}
