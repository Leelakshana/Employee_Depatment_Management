package com.bookmanagement.employeedepartmentmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Employee Response DTO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponseDto {

    @Schema(
            description = "Employee Id",
            example = "101"
    )
    private Long employeeId;

    @Schema(
            description = "First Name",
            example = "Apsana"
    )
    private String firstName;

    @Schema(
            description = "Last Name",
            example = "Shaik"
    )
    private String lastName;

    @Schema(
            description = "Email Id",
            example = "apsana@gmail.com"
    )
    private String emailId;

    @Schema(
            description = "Phone Number",
            example = "9876543210"
    )
    private String phoneNumber;

    @Schema(
            description = "Employee Salary",
            example = "50000"
    )
    private Double salary;

    @Schema(
            description = "Department Id",
            example = "1"
    )
    private Long departmentId;

    @Schema(
            description = "Department Name",
            example = "IT"
    )
    private String departmentName;

    @Schema(
            description = "Employee Status",
            example = "ACTIVE"
    )
    private String status;
}