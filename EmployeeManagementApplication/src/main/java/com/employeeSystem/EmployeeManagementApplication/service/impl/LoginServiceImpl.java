package com.employeeSystem.EmployeeManagementApplication.service.impl;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.employeeSystem.EmployeeManagementApplication.dto.EmployeeDTO;
import com.employeeSystem.EmployeeManagementApplication.dto.LoginRequest;
import com.employeeSystem.EmployeeManagementApplication.entity.Employee;
import com.employeeSystem.EmployeeManagementApplication.exception.IncorrectPassword;
import com.employeeSystem.EmployeeManagementApplication.exception.ResourceNotFound;
import com.employeeSystem.EmployeeManagementApplication.repository.EmployeeRepository;
import com.employeeSystem.EmployeeManagementApplication.service.LoginService;
import com.employeeSystem.EmployeeManagementApplication.utils.EmployeeMapper;
import com.employeeSystem.EmployeeManagementApplication.utils.TokenUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class LoginServiceImpl implements LoginService {

    private static final Logger log = LoggerFactory.getLogger(LoginServiceImpl.class);

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private RedisTemplate<String,Object>redisTemplate;

    private static long TOKEN_EXPIRY = 30;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private HttpServletResponse response;

    @Override
    public String login(LoginRequest request) {
        log.info("Attempting login for username: {}", request.getUsername());
        Employee employee = employeeRepository.findByUsername(request.getUsername());
        
        if(employee == null){
            log.info("Login failed: username {} not found", request.getUsername());
            throw new ResourceNotFound("Username not found", "Username", request.getUsername());
        }
        String password = employee.getPassword();
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        if(!passwordEncoder.matches(request.getPassword(),password)){
            log.info("Login failed: incorrect password for username: {}", request.getUsername());
            throw new IncorrectPassword("Username/Password is invalid");
        }

        String token = TokenUtil.generateToken();

        EmployeeDTO employeeDTO = EmployeeMapper.mapToEmployeeDTO(employee);

        redisTemplate.opsForValue().set(
            token,
            employeeDTO,
            TOKEN_EXPIRY,
            TimeUnit.MINUTES
        );

        log.info("Login successful for username: {}, token stored with expiry {} minutes", request.getUsername(), TOKEN_EXPIRY);
        return token;
    }

    @Override
    public void logout() throws IOException {
        String token = request.getHeader("Authorization");

        if(token == null){
            log.info("Logout failed: missing authorization token");
            response.setStatus(401);
            response.sendError(401, "Unauthorized");
            return;
        }
        redisTemplate.delete(token);
        log.info("Logout successful, token invalidated");
        return;
    }
}
