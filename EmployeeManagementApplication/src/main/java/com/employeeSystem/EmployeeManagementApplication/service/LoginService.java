package com.employeeSystem.EmployeeManagementApplication.service;

import java.io.IOException;

import com.employeeSystem.EmployeeManagementApplication.dto.LoginRequest;

public interface LoginService {
    public String login(LoginRequest login);
    public void logout() throws IOException;
}
