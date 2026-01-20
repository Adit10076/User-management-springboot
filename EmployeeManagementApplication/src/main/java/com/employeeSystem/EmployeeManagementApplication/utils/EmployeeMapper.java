package com.employeeSystem.EmployeeManagementApplication.utils;
import com.employeeSystem.EmployeeManagementApplication.dto.EmployeeDTO;
import com.employeeSystem.EmployeeManagementApplication.dto.CreateEmployeeDTO;
import com.employeeSystem.EmployeeManagementApplication.entity.Employee;
public class EmployeeMapper {
    public static EmployeeDTO mapToEmployeeDTO(Employee employee) {
        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setId(employee.getId());
        employeeDTO.setFirstname(employee.getFirstname());
        employeeDTO.setLastname(employee.getLastname());
        employeeDTO.setEmail(employee.getEmail());
        employeeDTO.setUsername(employee.getUsername());
        employeeDTO.setRole(employee.getRole());
        employeeDTO.setActive(employee.isActive());
        return employeeDTO;
    }

    public static Employee mapToEmployee(CreateEmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setId(dto.getId());
        employee.setFirstname(dto.getFirstname());
        employee.setLastname(dto.getLastname());
        employee.setEmail(dto.getEmail());
        employee.setUsername(dto.getUsername());
        employee.setPassword(dto.getPassword());
        employee.setRole(dto.getRole());
        employee.setActive(dto.isActive());
        return employee;
    }
}
