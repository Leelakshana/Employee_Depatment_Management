package com.bookmanagement.employeedepartmentmanagement.controller;

import com.bookmanagement.employeedepartmentmanagement.dto.DepartmentRequestDto;
import com.bookmanagement.employeedepartmentmanagement.dto.DepartmentResponseDto;
import com.bookmanagement.employeedepartmentmanagement.service.DepartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/departments")
@Tag(name = "Department API", description = "Department CRUD Operations")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @Operation(summary = "Save Department")
    @PostMapping
    public DepartmentResponseDto saveDepartment(@Valid @RequestBody DepartmentRequestDto dto) {
        return departmentService.saveDepartment(dto);
    }

    @Operation(summary = "Get Department By Id")
    @GetMapping("/{id}")
    public DepartmentResponseDto getDepartmentById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id);
    }

    @Operation(summary = "Get All Departments With Pagination")
    @GetMapping
    public List<DepartmentResponseDto> getAllDepartments(

            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "asc") String sortDirection) {

        return departmentService.getAllDepartments(
                page,
                size,
                sortDirection);
    }

    @Operation(summary = "Search Departments")
    @GetMapping("/search")
    public List<DepartmentResponseDto> searchDepartments(@RequestParam String keyword) {
        return departmentService.searchDepartments(keyword);
    }

    @Operation(summary = "Update Department")
    @PutMapping("/{id}")
    public DepartmentResponseDto updateDepartment(@PathVariable Long id,@Valid @RequestBody DepartmentRequestDto dto) {
        return departmentService.updateDepartment(id, dto);
    }

    @Operation(summary = "Delete Department")
    @DeleteMapping("/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        return departmentService.deleteDepartment(id);
    }


    @Operation(summary = "Toggle Department Status")
    @PutMapping("/toggle-status/{id}")
    public String toggleDepartmentStatus(
            @PathVariable Long id
    ) {

        return departmentService.toggleDepartmentStatus(
                id
        );
    }
}