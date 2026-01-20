package com.employeeSystem.EmployeeManagementApplication.service.impl;

import com.employeeSystem.EmployeeManagementApplication.dto.EmployeeDTO;
import com.employeeSystem.EmployeeManagementApplication.dto.CreateEmployeeDTO;
import com.employeeSystem.EmployeeManagementApplication.entity.Employee;
import com.employeeSystem.EmployeeManagementApplication.enums.Role;
import com.employeeSystem.EmployeeManagementApplication.exception.*;
import com.employeeSystem.EmployeeManagementApplication.repository.EmployeeRepository;
import com.employeeSystem.EmployeeManagementApplication.service.EmployeeService;
import com.employeeSystem.EmployeeManagementApplication.utils.EmployeeMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private HttpServletResponse response;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private RedisTemplate<String,Object> redisTemplate;

    @Override
    public EmployeeDTO createEmployee(CreateEmployeeDTO employeeDto) throws RuntimeException {

        log.info("Creating employee with username: {}", employeeDto.getUsername());
        // check email already exists
        Employee employe = employeeRepository.findByEmail(employeeDto.getEmail());
        if (employe != null)
            throw new EmailAlreadyExists();
        // check username already exists
        Employee employee2 = employeeRepository.findByUsername(employeeDto.getUsername());
        if (employee2 != null)
            throw new UsernameAlreadyExists();

        // map DTO to employee
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        // set employee role
        employee.setRole(employeeDto.getRole());
        // set employee email
        employee.setEmail(employeeDto.getEmail().toLowerCase());
        // hash the password
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode(employeeDto.getPassword());
        employee.setPassword(hash);
        try {
            Employee savedEmployee = employeeRepository.save(employee);
            log.info("Employee created with id: {}", savedEmployee.getId());
            return EmployeeMapper.mapToEmployeeDTO(savedEmployee);
        } catch (Exception e) {
            log.info("Employee creation failed for username: {} with error: {}", employeeDto.getUsername(), e.getMessage());
            throw new InternalServerError(e.getMessage());
        }

    }

    @Override
    public EmployeeDTO getEmployee(Long id) {
        log.info("Fetching employee with id: {}", id);
        //get id from token
        String token = request.getHeader("Authorization");
        EmployeeDTO token_value = (EmployeeDTO) redisTemplate.opsForValue().get(token);
        if(token_value==null){
            throw new ResourceNotFound("No token found", "token", null);
        }
        Long userId = token_value.getId();
        Role role = token_value.getRole();
        //get role
        if(role == Role.ADMIN){
            Employee employee = employeeRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFound("employee", "id", id));
            log.info("Fetched employee for admin request, id: {}", id);
            return EmployeeMapper.mapToEmployeeDTO(employee);
        }
        else{
            Employee employee = employeeRepository.findByRoleAndId(role, userId)
            .orElseThrow(()-> new ResourceNotFound("employee", "id in this role", id));

            log.info("Fetched employee for role {} with id {}", role, userId);
            return EmployeeMapper.mapToEmployeeDTO(employee);
        }
    }

    @Override
    public List<EmployeeDTO> getALlEmployees() {
        
        log.info("Fetching all employees for current user");
        String token = request.getHeader("Authorization");
        EmployeeDTO token_value = (EmployeeDTO) redisTemplate.opsForValue().get(token);
        if(token_value==null){
            throw new ResourceNotFound("No token found", "token", null);
        }
        Long userId = token_value.getId();
        Role role = token_value.getRole();
        if(role.equals(Role.ADMIN)){
            List<Employee> employees = employeeRepository.findAll();
            log.info("Admin fetched {} employees", employees.size());
            return employees.stream().map(EmployeeMapper::mapToEmployeeDTO).toList();
        }
        else{
            List<Employee>employees = employeeRepository.findByRole(role);
            log.info("User with role {} fetched {} employees", role, employees.size());
            return employees.stream().map(EmployeeMapper::mapToEmployeeDTO).toList();
        }
    }

    @Override
    public EmployeeDTO updateEmployee(EmployeeDTO employeeDTO, Long employeeId) throws IOException {

        log.info("Updating employee with id: {}", employeeId);
        if (employeeDTO == null) {
            throw new ValidationError("Employee empty");
        }
        String token = request.getHeader("Authorization");
        EmployeeDTO token_value = (EmployeeDTO) redisTemplate.opsForValue().get(token);
        if(token_value==null){
            throw new ResourceNotFound("No token found", "token", null);
        }
        Long userId = token_value.getId();

        if(!userId.equals(employeeId)){
            response.setStatus(403);
            response.sendError(403,"Unauthorized");
            return employeeDTO;
        }

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFound("employee", "id", employeeId));

        if (employeeDTO.getEmail() != null) {
            Employee existingEmailEmployee = employeeRepository.findByEmail(employeeDTO.getEmail());

            if (existingEmailEmployee != null && !existingEmailEmployee.getId().equals(employeeId)) {
                throw new EmailAlreadyExists();
            }
        }

        if (employeeDTO.getUsername() != null) {
            Employee existingUsernameEmployee = employeeRepository.findByUsername(employeeDTO.getUsername());

            if (existingUsernameEmployee != null && !existingUsernameEmployee.getId().equals(employeeId)) {
                throw new UsernameAlreadyExists();
            }
        }

        if (employeeDTO.getFirstname() != null)
            employee.setFirstname(employeeDTO.getFirstname());

        if (employeeDTO.getLastname() != null)
            employee.setLastname(employeeDTO.getLastname());

        if (employeeDTO.getEmail() != null)
            employee.setEmail(employeeDTO.getEmail());

        if (employeeDTO.getUsername() != null)
            employee.setUsername(employeeDTO.getUsername());

        if (employeeDTO.getRole() != null) {
            employee.setRole(employeeDTO.getRole());
        }

        try {
            Employee updatedEmployee = employeeRepository.save(employee);
            log.info("Employee updated with id: {}", updatedEmployee.getId());
            return EmployeeMapper.mapToEmployeeDTO(updatedEmployee);
        } catch (Exception e) {
            log.info("Update failed for employee id {} with error: {}", employeeId, e.getMessage());
            throw new InternalServerError(e.getMessage());
        }
    }

    @Override
    public EmployeeDTO deleteEmployee(Long employeeId) throws IOException {

        log.info("Deleting employee with id: {}", employeeId);
        String token = request.getHeader("Authorization");
        EmployeeDTO token_value = (EmployeeDTO) redisTemplate.opsForValue().get(token);
        if(token_value==null){
            throw new ResourceNotFound("No token found", "token", null);
        }
        Long userId = token_value.getId();
        Role role = token_value.getRole();
       
        if(role!=Role.ADMIN && !userId.equals(employeeId)){
            response.setStatus(403);
            response.sendError(403,"Unauthorized");
            log.info("Delete unauthorized for employee id: {}", employeeId);
            return null;
        }
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFound("Employee", "id", employeeId));
        employee.setActive(false);

        try {
            employeeRepository.save(employee);
        } catch (Exception e) {
            log.info("Delete failed for employee id {} with error: {}", employeeId, e.getMessage());
            throw new InternalServerError(e.getMessage());
        }
        log.info("Employee deleted (soft) with id: {}", employeeId);
        return EmployeeMapper.mapToEmployeeDTO(employee);
    }
}
