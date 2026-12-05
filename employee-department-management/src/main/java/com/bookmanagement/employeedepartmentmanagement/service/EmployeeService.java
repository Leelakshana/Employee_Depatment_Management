package com.bookmanagement.employeedepartmentmanagement.service;

import com.bookmanagement.employeedepartmentmanagement.dto.EmployeeRequestDto;
import com.bookmanagement.employeedepartmentmanagement.dto.EmployeeResponseDto;

import java.util.List;

public interface EmployeeService {

    EmployeeResponseDto saveEmployee(EmployeeRequestDto dto);

    EmployeeResponseDto getEmployeeById(Long id);
    List<EmployeeResponseDto> getAllEmployees(
            int page,
            int size,
            String sortDirection
    );

    EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto dto);

    String deleteEmployee(Long id);

    EmployeeResponseDto getEmployeeProfile(String username);

    List<EmployeeResponseDto> searchEmployees(String keyword);

    String toggleEmployeeStatus(Long id);
}