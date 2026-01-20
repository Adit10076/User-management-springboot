package com.employeeSystem.EmployeeManagementApplication.controller;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.employeeSystem.EmployeeManagementApplication.dto.CommonResponse;
import com.employeeSystem.EmployeeManagementApplication.dto.LoginRequest;
import com.employeeSystem.EmployeeManagementApplication.service.LoginService;
import jakarta.validation.Valid;


@RequestMapping("/api/v1/auth")
@RestController
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    @Autowired
    private LoginService loginService;
    
    @PostMapping("/login")
    public ResponseEntity<CommonResponse<Map<String,String>>> login(@Valid @RequestBody LoginRequest request){
        log.info("Login request received for username: {}", request.getUsername());
        String token = loginService.login(request);
        Map<String,String>mpp = new HashMap<>();
        mpp.put("token", token);
        CommonResponse<Map<String,String>> commonResponse = new CommonResponse<>(
            LocalDateTime.now(),
            HttpStatus.CREATED.value(),
            true,
            "Token Created Successfully",
            mpp
            );

        log.info("Login successful, token issued for username: {}", request.getUsername());
        return new ResponseEntity<>(commonResponse,HttpStatus.CREATED);
    }
    @GetMapping("/logout")
    public ResponseEntity<CommonResponse<String>>logout() throws IOException{
        log.info("Logout request received");
        loginService.logout();

        CommonResponse<String> commonResponse = new CommonResponse<>(
            LocalDateTime.now(),
            HttpStatus.OK.value(),
            true,
            "Logged out Successfully",
            null
        );
        log.info("Logout completed");
        return new ResponseEntity<>(commonResponse,HttpStatus.OK);
    }
}
