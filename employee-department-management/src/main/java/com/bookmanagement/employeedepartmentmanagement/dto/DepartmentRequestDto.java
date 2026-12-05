package com.bookmanagement.employeedepartmentmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Department Request DTO")
public class DepartmentRequestDto {

    @NotBlank(message = "Department Name is Required")
    @Size(min = 2, max = 50, message = "Department Name must be between 2 and 50 characters")
    @Schema(description = "Department Name", example = "IT")
    private String departmentName;

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}