package com.employeeSystem.EmployeeManagementApplication.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class EmailAlreadyExists extends RuntimeException {
    public EmailAlreadyExists() {
        super("Email Already Exists. Please try another email");
    }
}
