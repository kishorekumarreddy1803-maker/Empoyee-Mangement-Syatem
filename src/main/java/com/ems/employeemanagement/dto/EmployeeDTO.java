package com.ems.employeemanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class EmployeeDTO {
    private Long id;

    @NotBlank(message = "Employee ID is required")
    private String employeeId;

    @NotBlank(message = "First Name is required")
    private String firstName;

    @NotBlank(message = "Last Name is required")
    private String lastName;

    @Email(message = "Valid email is required")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    private String gender;
    private LocalDate dateOfBirth;

    @NotNull(message = "Department ID is required")
    private Long departmentId;

    private String departmentName;
    private String designation;
    private Double salary;
    private LocalDate joiningDate;
    private String address;
    private String profileImage;

    public EmployeeDTO() {}

    public EmployeeDTO(Long id, String employeeId, String firstName, String lastName, String email, String phoneNumber, String gender, LocalDate dateOfBirth, Long departmentId, String departmentName, String designation, Double salary, LocalDate joiningDate, String address, String profileImage) {
        this.id = id;
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.designation = designation;
        this.salary = salary;
        this.joiningDate = joiningDate;
        this.address = address;
        this.profileImage = profileImage;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }
    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }
    public LocalDate getJoiningDate() { return joiningDate; }
    public void setJoiningDate(LocalDate joiningDate) { this.joiningDate = joiningDate; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

    public static EmployeeDTOBuilder builder() {
        return new EmployeeDTOBuilder();
    }

    public static class EmployeeDTOBuilder {
        private Long id;
        private String employeeId;
        private String firstName;
        private String lastName;
        private String email;
        private String phoneNumber;
        private String gender;
        private LocalDate dateOfBirth;
        private Long departmentId;
        private String departmentName;
        private String designation;
        private Double salary;
        private LocalDate joiningDate;
        private String address;
        private String profileImage;

        public EmployeeDTOBuilder id(Long id) { this.id = id; return this; }
        public EmployeeDTOBuilder employeeId(String employeeId) { this.employeeId = employeeId; return this; }
        public EmployeeDTOBuilder firstName(String firstName) { this.firstName = firstName; return this; }
        public EmployeeDTOBuilder lastName(String lastName) { this.lastName = lastName; return this; }
        public EmployeeDTOBuilder email(String email) { this.email = email; return this; }
        public EmployeeDTOBuilder phoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public EmployeeDTOBuilder gender(String gender) { this.gender = gender; return this; }
        public EmployeeDTOBuilder dateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; return this; }
        public EmployeeDTOBuilder departmentId(Long departmentId) { this.departmentId = departmentId; return this; }
        public EmployeeDTOBuilder departmentName(String departmentName) { this.departmentName = departmentName; return this; }
        public EmployeeDTOBuilder designation(String designation) { this.designation = designation; return this; }
        public EmployeeDTOBuilder salary(Double salary) { this.salary = salary; return this; }
        public EmployeeDTOBuilder joiningDate(LocalDate joiningDate) { this.joiningDate = joiningDate; return this; }
        public EmployeeDTOBuilder address(String address) { this.address = address; return this; }
        public EmployeeDTOBuilder profileImage(String profileImage) { this.profileImage = profileImage; return this; }

        public EmployeeDTO build() {
            return new EmployeeDTO(id, employeeId, firstName, lastName, email, phoneNumber, gender, dateOfBirth, departmentId, departmentName, designation, salary, joiningDate, address, profileImage);
        }
    }
}
