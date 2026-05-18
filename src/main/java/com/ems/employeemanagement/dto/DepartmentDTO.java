package com.ems.employeemanagement.dto;

import jakarta.validation.constraints.NotBlank;

public class DepartmentDTO {
    private Long id;

    @NotBlank(message = "Department Name is required")
    private String name;

    private String description;

    public DepartmentDTO() {}

    public DepartmentDTO(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public static DepartmentDTOBuilder builder() {
        return new DepartmentDTOBuilder();
    }

    public static class DepartmentDTOBuilder {
        private Long id;
        private String name;
        private String description;

        public DepartmentDTOBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public DepartmentDTOBuilder name(String name) {
            this.name = name;
            return this;
        }

        public DepartmentDTOBuilder description(String description) {
            this.description = description;
            return this;
        }

        public DepartmentDTO build() {
            return new DepartmentDTO(id, name, description);
        }
    }
}
