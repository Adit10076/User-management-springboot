package com.employeeSystem.EmployeeManagementApplication.repository;

import com.employeeSystem.EmployeeManagementApplication.entity.Employee;
import com.employeeSystem.EmployeeManagementApplication.enums.Role;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    Employee findByEmail(String email);
    
    Employee findByUsername(String username);

    List<Employee> findByRole(Role role);

    Optional<Employee> findByRoleAndId(Role role , Long id);
}

