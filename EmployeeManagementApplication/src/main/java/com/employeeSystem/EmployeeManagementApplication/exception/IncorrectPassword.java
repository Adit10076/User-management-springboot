package com.employeeSystem.EmployeeManagementApplication.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class IncorrectPassword extends RuntimeException {
    public IncorrectPassword(String message) {
        super(
                message
        );
    }
}
