package com.ems.employeemanagement.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String employeeId;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String phoneNumber;

    private String gender;
    private LocalDate dateOfBirth;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "department_id")
    private Department department;

    private String designation;
    private Double salary;
    private LocalDate joiningDate;

    @Column(length = 500)
    private String address;
    private String profileImage;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    public Employee() {}

    public Employee(Long id, String employeeId, String firstName, String lastName, String email, String phoneNumber, String gender, LocalDate dateOfBirth, Department department, String designation, Double salary, LocalDate joiningDate, String address, String profileImage, User user) {
        this.id = id;
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.joiningDate = joiningDate;
        this.address = address;
        this.profileImage = profileImage;
        this.user = user;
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
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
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
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public static EmployeeBuilder builder() {
        return new EmployeeBuilder();
    }

    public static class EmployeeBuilder {
        private Long id;
        private String employeeId;
        private String firstName;
        private String lastName;
        private String email;
        private String phoneNumber;
        private String gender;
        private LocalDate dateOfBirth;
        private Department department;
        private String designation;
        private Double salary;
        private LocalDate joiningDate;
        private String address;
        private String profileImage;
        private User user;

        public EmployeeBuilder id(Long id) { this.id = id; return this; }
        public EmployeeBuilder employeeId(String employeeId) { this.employeeId = employeeId; return this; }
        public EmployeeBuilder firstName(String firstName) { this.firstName = firstName; return this; }
        public EmployeeBuilder lastName(String lastName) { this.lastName = lastName; return this; }
        public EmployeeBuilder email(String email) { this.email = email; return this; }
        public EmployeeBuilder phoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public EmployeeBuilder gender(String gender) { this.gender = gender; return this; }
        public EmployeeBuilder dateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; return this; }
        public EmployeeBuilder department(Department department) { this.department = department; return this; }
        public EmployeeBuilder designation(String designation) { this.designation = designation; return this; }
        public EmployeeBuilder salary(Double salary) { this.salary = salary; return this; }
        public EmployeeBuilder joiningDate(LocalDate joiningDate) { this.joiningDate = joiningDate; return this; }
        public EmployeeBuilder address(String address) { this.address = address; return this; }
        public EmployeeBuilder profileImage(String profileImage) { this.profileImage = profileImage; return this; }
        public EmployeeBuilder user(User user) { this.user = user; return this; }

        public Employee build() {
            return new Employee(id, employeeId, firstName, lastName, email, phoneNumber, gender, dateOfBirth, department, designation, salary, joiningDate, address, profileImage, user);
        }
    }
}
