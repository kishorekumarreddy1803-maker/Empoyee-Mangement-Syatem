package com.ems.employeemanagement.dto;

import java.util.List;
import java.util.Map;

public class DashboardStatsDTO {
    private long totalEmployees;
    private long totalDepartments;
    private List<EmployeeDTO> recentlyAddedEmployees;
    private Map<String, Long> departmentWiseEmployeeCount;

    public DashboardStatsDTO() {}

    public DashboardStatsDTO(long totalEmployees, long totalDepartments, List<EmployeeDTO> recentlyAddedEmployees, Map<String, Long> departmentWiseEmployeeCount) {
        this.totalEmployees = totalEmployees;
        this.totalDepartments = totalDepartments;
        this.recentlyAddedEmployees = recentlyAddedEmployees;
        this.departmentWiseEmployeeCount = departmentWiseEmployeeCount;
    }

    public long getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(long totalEmployees) {
        this.totalEmployees = totalEmployees;
    }

    public long getTotalDepartments() {
        return totalDepartments;
    }

    public void setTotalDepartments(long totalDepartments) {
        this.totalDepartments = totalDepartments;
    }

    public List<EmployeeDTO> getRecentlyAddedEmployees() {
        return recentlyAddedEmployees;
    }

    public void setRecentlyAddedEmployees(List<EmployeeDTO> recentlyAddedEmployees) {
        this.recentlyAddedEmployees = recentlyAddedEmployees;
    }

    public Map<String, Long> getDepartmentWiseEmployeeCount() {
        return departmentWiseEmployeeCount;
    }

    public void setDepartmentWiseEmployeeCount(Map<String, Long> departmentWiseEmployeeCount) {
        this.departmentWiseEmployeeCount = departmentWiseEmployeeCount;
    }

    public static DashboardStatsDTOBuilder builder() {
        return new DashboardStatsDTOBuilder();
    }

    public static class DashboardStatsDTOBuilder {
        private long totalEmployees;
        private long totalDepartments;
        private List<EmployeeDTO> recentlyAddedEmployees;
        private Map<String, Long> departmentWiseEmployeeCount;

        public DashboardStatsDTOBuilder totalEmployees(long totalEmployees) {
            this.totalEmployees = totalEmployees;
            return this;
        }

        public DashboardStatsDTOBuilder totalDepartments(long totalDepartments) {
            this.totalDepartments = totalDepartments;
            return this;
        }

        public DashboardStatsDTOBuilder recentlyAddedEmployees(List<EmployeeDTO> recentlyAddedEmployees) {
            this.recentlyAddedEmployees = recentlyAddedEmployees;
            return this;
        }

        public DashboardStatsDTOBuilder departmentWiseEmployeeCount(Map<String, Long> departmentWiseEmployeeCount) {
            this.departmentWiseEmployeeCount = departmentWiseEmployeeCount;
            return this;
        }

        public DashboardStatsDTO build() {
            return new DashboardStatsDTO(totalEmployees, totalDepartments, recentlyAddedEmployees, departmentWiseEmployeeCount);
        }
    }
}
