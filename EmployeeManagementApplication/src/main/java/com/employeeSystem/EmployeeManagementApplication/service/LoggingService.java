package com.employeeSystem.EmployeeManagementApplication.service;
import com.employeeSystem.EmployeeManagementApplication.entity.Logs;
import org.aspectj.lang.ProceedingJoinPoint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface LoggingService {
    public Object loggingActivity(ProceedingJoinPoint joinPoint) throws Throwable;
    public String getClientIp();
    public String convertToString(Logs logs);
    public Page<Logs> viewAllLogs(String username, Pageable pageable);


}
