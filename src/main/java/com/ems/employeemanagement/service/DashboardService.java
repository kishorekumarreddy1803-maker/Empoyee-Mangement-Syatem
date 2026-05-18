package com.ems.employeemanagement.service;

import com.ems.employeemanagement.dto.DashboardStatsDTO;
import com.ems.employeemanagement.dto.EmployeeDTO;
import com.ems.employeemanagement.entity.Department;
import com.ems.employeemanagement.entity.Employee;
import com.ems.employeemanagement.repository.DepartmentRepository;
import com.ems.employeemanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public DashboardService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public DashboardStatsDTO getStats() {
        long totalEmployees = employeeRepository.count();
        long totalDepartments = departmentRepository.count();
        
        List<Department> departments = departmentRepository.findAll();
        Map<String, Long> deptStats = departments.stream().collect(Collectors.toMap(
            Department::getName,
            d -> employeeRepository.countByDepartmentId(d.getId())
        ));

        List<Employee> recentEmps = employeeRepository.findTop5ByOrderByJoiningDateDesc();
        List<EmployeeDTO> recentlyAddedEmployees = recentEmps.stream().map(emp -> EmployeeDTO.builder()
                .id(emp.getId())
                .firstName(emp.getFirstName())
                .lastName(emp.getLastName())
                .departmentName(emp.getDepartment() != null ? emp.getDepartment().getName() : null)
                .designation(emp.getDesignation())
                .build()).collect(Collectors.toList());

        return DashboardStatsDTO.builder()
                .totalEmployees(totalEmployees)
                .totalDepartments(totalDepartments)
                .recentlyAddedEmployees(recentlyAddedEmployees)
                .departmentWiseEmployeeCount(deptStats)
                .build();
    }
}
