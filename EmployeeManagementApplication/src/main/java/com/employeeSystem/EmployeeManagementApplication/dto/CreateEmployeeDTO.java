package com.employeeSystem.EmployeeManagementApplication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CreateEmployeeDTO extends EmployeeDTO{
    @NotBlank(message = "Password cannot be empty")
    @Size(min = 8, message = "Password must be at least 8 characters Long")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z]).{8,20}$",
            message = "Password must be 8 characters Long and contain at least one uppercase letter, one lowercase letter.")
    private String password;

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}
