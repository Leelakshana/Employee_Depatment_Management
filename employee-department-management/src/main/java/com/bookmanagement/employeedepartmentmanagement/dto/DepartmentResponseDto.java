package com.bookmanagement.employeedepartmentmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Department Response DTO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentResponseDto {

    @Schema(description = "Department Id", example = "1")
    private Long departmentId;

    @Schema(description = "Department Name", example = "IT")
    private String departmentName;

    @Schema(description = "Department Status", example = "ACTIVE")
    private String status;
}