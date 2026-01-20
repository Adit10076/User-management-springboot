package com.employeeSystem.EmployeeManagementApplication.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "logs")
public class Logs {
    @Id
    @GeneratedValue
    private Long id;

    @Column(name = "timestamp" , nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "client_ip" , nullable = false)
    private String clientIP;

    @Column(name = "username" , nullable = false)
    private String username;

    @Column(name = "role" , nullable = false)
    private String role;

    @Column(name = "action" , nullable = false)
    private String action;
    @Column(name = "status" , nullable = false)
    private String status;
    @Column(name="execution_time",nullable = false)
    private long executionTimeMs;
    

    public Long getId() {
        return id;
    }
    public long getExecutionTimeMs(){
        return executionTimeMs;
    }
    public void setExecutionTimeMs(long executionTimeMs){
        this.executionTimeMs = executionTimeMs;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public String getStatus(){
        return status;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }


    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getClientIP() {
        return clientIP;
    }

    public void setClientIP(String clientIP) {
        this.clientIP = clientIP;
    }
}
