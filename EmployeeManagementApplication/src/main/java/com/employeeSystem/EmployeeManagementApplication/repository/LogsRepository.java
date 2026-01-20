package com.employeeSystem.EmployeeManagementApplication.repository;

import com.employeeSystem.EmployeeManagementApplication.entity.Logs;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogsRepository extends JpaRepository<Logs , Long> {
    public Page<Logs>findByUsername(String username , Pageable pageable);

}
