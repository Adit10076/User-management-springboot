package com.employeeSystem.EmployeeManagementApplication.controller;
import com.employeeSystem.EmployeeManagementApplication.dto.CommonResponse;
import com.employeeSystem.EmployeeManagementApplication.dto.EmployeeDTO;
import com.employeeSystem.EmployeeManagementApplication.dto.CreateEmployeeDTO;
import com.employeeSystem.EmployeeManagementApplication.service.EmployeeService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);
    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<CommonResponse<EmployeeDTO>> createEmployee(
            @Valid @RequestBody CreateEmployeeDTO employeeDTO) {
        log.info("Request received to create employee with username: {}", employeeDTO.getUsername());
        EmployeeDTO savedEmployee = employeeService.createEmployee(employeeDTO);

        CommonResponse<EmployeeDTO> response = new CommonResponse<>(
                LocalDateTime.now(),
                HttpStatus.CREATED.value(),
                true,
                "Created Successfully",
                savedEmployee);
        log.info("Employee created with username: {}", savedEmployee.getUsername());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<CommonResponse<List<EmployeeDTO>>> getAll() {
        log.info("Request received to fetch all employees");
        List<EmployeeDTO> AllEmployees = employeeService.getALlEmployees();
        CommonResponse<List<EmployeeDTO>> commonResponse = new CommonResponse<>(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                true,
                "Fetched Successfully",
                AllEmployees);
        log.info("Fetched {} employees", AllEmployees.size());
        return new ResponseEntity<>(commonResponse, HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<CommonResponse<EmployeeDTO>> getEmployee(@Valid @PathVariable Long id) {
        log.info("Request received to fetch employee with id: {}", id);
        EmployeeDTO savedEmployee = employeeService.getEmployee(id);
        CommonResponse<EmployeeDTO> commonResponse = new CommonResponse<>(LocalDateTime.now(),
                HttpStatus.OK.value(),
                true,
                "Fetched Successfully",
                savedEmployee);
        log.info("Employee fetched with id: {}", id);
        return new ResponseEntity<>(commonResponse, HttpStatus.OK);

    }

    @PutMapping("/{id}")
    public ResponseEntity<CommonResponse<EmployeeDTO>> updateEmployee(@Valid @RequestBody EmployeeDTO EmployeeDto,
            @PathVariable Long id) throws IOException {
        log.info("Request received to update employee with id: {}", id);
        EmployeeDTO savedEmployee = employeeService.updateEmployee(EmployeeDto, id);
        CommonResponse<EmployeeDTO> commonResponse = new CommonResponse<>(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                true,
                "Updated Employee successfully",
                savedEmployee);
        log.info("Employee updated with id: {}", id);
        return new ResponseEntity<>(commonResponse, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<CommonResponse<EmployeeDTO>> deleteEmployee(@Valid @PathVariable Long id) throws IOException {
        log.info("Request received to delete employee with id: {}", id);
        EmployeeDTO savedEmployee = employeeService.deleteEmployee(id);
        CommonResponse<EmployeeDTO> commonResponse = new CommonResponse<>(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                true,
                "Updated Employee successfully",
                savedEmployee);
        log.info("Employee deleted with id: {}", id);
        return new ResponseEntity<>(commonResponse, HttpStatus.OK);
    }
}
