package com.employeeSystem.EmployeeManagementApplication.dto;

import com.employeeSystem.EmployeeManagementApplication.enums.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class EmployeeDTO {

        private Long id;

        @NotNull(message = "First name cannot be null")
        @NotBlank(message = "First name cannot be blank")
        @Pattern(regexp = "^[A-Za-z]{2,30}$", message = "First name must contain only letters (2–30 characters)")
        private String firstname;

        @NotNull(message = "Last name cannot be null")
        private String lastname;

        @NotBlank(message = "Email cannot be empty")
        @Pattern(regexp = "^[A-Za-z0-9._]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", message = "Invalid email format")
        private String email;

        @NotNull(message = "Role cannot be null")
        private Role role = Role.USER;

        @NotNull(message = "Username cannot be null")
        @NotBlank(message = "Username cannot be blank")
        private String username;

        private Boolean isActive = true;

        public EmployeeDTO() {
        }

        public EmployeeDTO(
                        Long id,
                        String firstname,
                        String lastname,
                        String email,
                        Role role,
                        String username,
                        Boolean isActive) {
                this.id = id;
                this.firstname = firstname;
                this.lastname = lastname;
                this.email = email;
                this.role = role;
                this.username = username;
                this.isActive = isActive;
        }
        public void setId(Long id){
                this.id = id;
        }
        public Long getId(){
                return id;
        }
        public String getFirstname() {
                return firstname;
        }

        public void setFirstname(String firstname) {
                this.firstname = firstname;
        }

        public String getLastname() {
                return lastname;
        }

        public void setLastname(String lastname) {
                this.lastname = lastname;
        }

        public String getEmail() {
                return email;
        }

        public void setEmail(String email) {
                this.email = email;
        }

        public Role getRole() {
                return role;
        }

        public void setRole(Role role) {
                this.role = role;
        }

        public String getUsername() {
                return username;
        }

        public void setUsername(String username) {
                this.username = username;
        }

        public boolean isActive() {
                return isActive;
        }

        public void setActive(boolean active) {
                isActive = active;
        }
}
