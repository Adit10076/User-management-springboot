package com.employeeSystem.EmployeeManagementApplication.controller;


import com.employeeSystem.EmployeeManagementApplication.dto.CommonResponse;
import com.employeeSystem.EmployeeManagementApplication.dto.PageResponse;
import com.employeeSystem.EmployeeManagementApplication.entity.Logs;
import com.employeeSystem.EmployeeManagementApplication.exception.InternalServerError;
import com.employeeSystem.EmployeeManagementApplication.service.LoggingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/logs")
public class LogsController {
    private static final Logger log = LoggerFactory.getLogger(LogsController.class);
    @Autowired
    private LoggingService loggingService;


    @GetMapping
    public ResponseEntity<CommonResponse<PageResponse<Logs>>>viewAllLogs(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "3") int size,
        @RequestParam(defaultValue = "timestamp") String sortBy,
        @RequestParam(defaultValue = "dsc") String sortOrder,
        @RequestParam(required = false) String username
    ){
        try{
            log.info("Request received to view logs page: {}, size: {}, sortBy: {}, sortOrder: {}, username: {}", page, size, sortBy, sortOrder, username);
            Sort sort = sortOrder.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
            Pageable pageable = PageRequest.of(page, size, sort);
            Page<Logs> logs = loggingService.viewAllLogs(username, pageable);
            PageResponse<Logs>pageResponse = new PageResponse<>(logs);
            CommonResponse<PageResponse<Logs>>commonResponse = new CommonResponse<>(
                    LocalDateTime.now(),
                    HttpStatus.OK.value(),
                    true,
                    "Logs fetched successfully",
                    pageResponse
            );
            log.info("Logs fetched successfully, total elements: {}", logs.getTotalElements());
            return new ResponseEntity<>(commonResponse , HttpStatus.OK);
        } catch (Exception e) {
            log.info("Failed to fetch logs with error: {}", e.getMessage());
            throw new InternalServerError(e.getMessage());
        }
    }
}
