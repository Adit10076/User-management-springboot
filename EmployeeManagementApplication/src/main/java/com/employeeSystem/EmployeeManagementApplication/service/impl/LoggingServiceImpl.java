package com.employeeSystem.EmployeeManagementApplication.service.impl;

import com.employeeSystem.EmployeeManagementApplication.dto.EmployeeDTO;
import com.employeeSystem.EmployeeManagementApplication.entity.Employee;
import com.employeeSystem.EmployeeManagementApplication.entity.Logs;
import com.employeeSystem.EmployeeManagementApplication.enums.Role;
import com.employeeSystem.EmployeeManagementApplication.repository.EmployeeRepository;
import com.employeeSystem.EmployeeManagementApplication.repository.LogsRepository;
import com.employeeSystem.EmployeeManagementApplication.service.LoggingService;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

@Aspect
@Component
public class LoggingServiceImpl implements LoggingService {

    private static final Logger log = LoggerFactory.getLogger(LoggingServiceImpl.class);

    @Autowired
    private LogsRepository logsRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private HttpServletRequest request;

    @Around("""
        execution(* com.employeeSystem.EmployeeManagementApplication.service.*.*(..))
    """)
    public Object loggingActivity(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();
        String status = "SUCCESS";

        try {
            log.info("Executing service method: {}", joinPoint.getSignature().toShortString());
            return joinPoint.proceed();
        } catch (Exception ex) {
            status = "FAILED";
            log.info("Service method failed: {} with message: {}", joinPoint.getSignature().toShortString(), ex.getMessage());
            throw ex;
        } finally {
            saveAuditLog(joinPoint, status, startTime);
        }
    }

    private void saveAuditLog(ProceedingJoinPoint joinPoint, String status, long startTime) {
        log.info("Starting Logging service for method: {}", joinPoint.getSignature().toShortString());
        
        String action = "Called Action: " + joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        EmployeeDTO dto = null;
        Long employeeId = null;

        for (Object arg : args) {
            if (arg instanceof EmployeeDTO) {
                dto = (EmployeeDTO) arg;
            } else if (arg instanceof Long) {
                employeeId = (Long) arg;
            }
        }
        //thread local
        String username = "";
        String email = "";
        Role role = Role.USER; 

        if (employeeId != null) {
            Employee employee = employeeRepository.findById(employeeId).orElse(null);
            if (employee != null) {
                username = employee.getUsername();
                email = employee.getEmail();
                role = employee.getRole(); 
            }
        }

        if (dto != null) {
            if (dto.getUsername() != null) username = dto.getUsername();
            if (dto.getEmail() != null) email = dto.getEmail();
            if (dto.getRole() != null) role = dto.getRole();
        }

        Logs logs = new Logs();
        logs.setAction(action);
        logs.setTimestamp(LocalDateTime.now());
        logs.setUsername(username);
        logs.setRole(role.name());
        logs.setClientIP(getClientIp());
        logs.setStatus(status);
        logs.setExecutionTimeMs(System.currentTimeMillis() - startTime);

        try {
            log.info("Audit logs in Real Time: {}", convertToString(logs));
            logsRepository.save(logs);
        } catch (Exception e) {
            log.info("Audit logging failed: {}", e.getMessage());
        }
    }

    @Override
    public String getClientIp() {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty()) {
            ip = request.getRemoteAddr();
        }
        return ip.split(",")[0];
    }

    @Override
    public String convertToString(Logs logs) {
        return "Logs{" +
                "action='" + logs.getAction() + '\'' +
                ", timestamp=" + logs.getTimestamp() +
                ", username='" + logs.getUsername() + '\'' +
                ", role='" + logs.getRole() + '\'' +
                ", clientIP='" + logs.getClientIP() + '\'' +
                ", status='" + logs.getStatus() + '\'' +
                ", executionTimeMs=" + logs.getExecutionTimeMs() +
                '}';
    }

    @Override
    public Page<Logs> viewAllLogs(String username, Pageable pageable) {
        if (username == null || username.isEmpty()) {
            return logsRepository.findAll(pageable);
        }
        return logsRepository.findByUsername(username, pageable);
    }
}
