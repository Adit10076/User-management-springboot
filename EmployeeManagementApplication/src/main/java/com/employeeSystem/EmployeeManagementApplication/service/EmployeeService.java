package com.employeeSystem.EmployeeManagementApplication.service;

import com.employeeSystem.EmployeeManagementApplication.dto.EmployeeDTO;
import com.employeeSystem.EmployeeManagementApplication.dto.CreateEmployeeDTO;

import java.io.IOException;
import java.util.List;

public interface EmployeeService {
    EmployeeDTO createEmployee(CreateEmployeeDTO employeeDTO);
    List<EmployeeDTO> getALlEmployees();
    EmployeeDTO updateEmployee(EmployeeDTO employeeDTO , Long employeeId) throws IOException;
    EmployeeDTO deleteEmployee(Long employeeId) throws IOException;
    EmployeeDTO getEmployee(Long Id);
}
