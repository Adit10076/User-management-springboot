package com.employeeSystem.EmployeeManagementApplication.enums;
import com.fasterxml.jackson.annotation.JsonCreator;

public enum Role {
    ADMIN,
    USER,
    MANAGER,
    HR;
    @JsonCreator
    //factory method jackson se call hota
    public static Role fromValue(String value) {
        return Role.valueOf(value.trim().toUpperCase());
    }
}
