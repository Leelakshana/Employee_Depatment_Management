package com.bookmanagement.employeedepartmentmanagement.controller;

import com.bookmanagement.employeedepartmentmanagement.dto.EmployeeRequestDto;
import com.bookmanagement.employeedepartmentmanagement.dto.EmployeeResponseDto;
import com.bookmanagement.employeedepartmentmanagement.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
@Tag(
        name = "Employee API",
        description = "Employee CRUD Operations"
)
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Operation(summary = "Save Employee")
    @PostMapping
    public EmployeeResponseDto saveEmployee(
            @Valid @RequestBody EmployeeRequestDto dto
    ) {

        return employeeService.saveEmployee(dto);
    }

    @Operation(summary = "Get Employee By Id")
    @GetMapping("/{id}")
    public EmployeeResponseDto getEmployeeById(
            @PathVariable Long id
    ) {

        return employeeService.getEmployeeById(id);
    }

    @Operation(summary = "Get All Employees")
    @GetMapping
    public List<EmployeeResponseDto> getAllEmployees(

            @RequestParam(defaultValue = "1")
            int page,

            @RequestParam(defaultValue = "5")
            int size,

            @RequestParam(defaultValue = "asc")
            String sortDirection
    ) {

        return employeeService.getAllEmployees(
                page,
                size,
                sortDirection
        );
    }

    @Operation(summary = "Update Employee")
    @PutMapping("/{id}")
    public EmployeeResponseDto updateEmployee(

            @PathVariable Long id,

            @Valid
            @RequestBody EmployeeRequestDto dto
    ) {

        return employeeService.updateEmployee(
                id,
                dto
        );
    }

    @Operation(summary = "Delete Employee")
    @DeleteMapping("/{id}")
    public String deleteEmployee(
            @PathVariable Long id
    ) {

        return employeeService.deleteEmployee(id);
    }

    @Operation(summary = "Get Employee Profile By Username")
    @GetMapping("/profile/{username}")
    public EmployeeResponseDto getEmployeeProfile(
            @PathVariable String username
    ) {

        return employeeService.getEmployeeProfile(
                username
        );
    }

    @Operation(summary = "Search Employee By Employee Id Or Employee Name")
    @GetMapping("/search")
    public List<EmployeeResponseDto> searchEmployees(
            @RequestParam String keyword
    ) {

        return employeeService.searchEmployees(
                keyword
        );
    }

    @Operation(summary = "Toggle Employee Status")
    @PutMapping("/status/{id}")
    public String toggleEmployeeStatus(
            @PathVariable Long id
    ) {

        return employeeService.toggleEmployeeStatus(
                id
        );
    }
}