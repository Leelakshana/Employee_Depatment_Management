package com.bookmanagement.employeedepartmentmanagement.service;

import com.bookmanagement.employeedepartmentmanagement.dto.DepartmentRequestDto;
import com.bookmanagement.employeedepartmentmanagement.dto.DepartmentResponseDto;

import java.util.List;

public interface DepartmentService {

    DepartmentResponseDto saveDepartment(DepartmentRequestDto dto);

    List<DepartmentResponseDto> getAllDepartments(
            int page,
            int size,
            String sortDirection
    );

    DepartmentResponseDto getDepartmentById(Long id);

    DepartmentResponseDto updateDepartment(Long id, DepartmentRequestDto dto);

    String deleteDepartment(Long id);

    List<DepartmentResponseDto> searchDepartments(String keyword);

    String toggleDepartmentStatus(Long id);
}