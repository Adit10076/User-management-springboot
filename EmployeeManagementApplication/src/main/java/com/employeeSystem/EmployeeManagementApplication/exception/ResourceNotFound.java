package com.employeeSystem.EmployeeManagementApplication.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFound extends RuntimeException{
    public ResourceNotFound(String resource , String field , Object value){
        super(resource +" Not Found : "+field+" "+value);
    }
}

