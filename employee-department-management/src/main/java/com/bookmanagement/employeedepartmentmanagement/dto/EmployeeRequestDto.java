package com.bookmanagement.employeedepartmentmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Employee Request DTO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequestDto {


    @NotBlank(message = "First Name is Required")
    @Size(
            min = 2,
            max = 30,
            message = "First Name must be between 2 and 30 characters"
    )
    @Schema(
            description = "First Name",
            example = "Apsana"
    )
    private String firstName;

    @NotBlank(message = "Last Name is Required")
    @Size(
            min = 2,
            max = 30,
            message = "Last Name must be between 2 and 30 characters"
    )
    @Schema(
            description = "Last Name",
            example = "Shaik"
    )
    private String lastName;

    @NotBlank(message = "Email Id is Required")
    @Email(message = "Enter Valid Email Id")
    @Schema(
            description = "Email Id",
            example = "apsana@gmail.com"
    )
    private String emailId;

    @NotBlank(message = "Phone Number is Required")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone Number must be 10 digits"
    )
    @Schema(
            description = "Phone Number",
            example = "9876543210"
    )
    private String phoneNumber;

    @NotNull(message = "Salary is Required")
    @Positive(message = "Salary must be greater than 0")
    @Schema(
            description = "Employee Salary",
            example = "50000"
    )
    private Double salary;

    @NotNull(message = "Department Id is Required")
    @Schema(
            description = "Department Id",
            example = "1"
    )
    private Long departmentId;
}