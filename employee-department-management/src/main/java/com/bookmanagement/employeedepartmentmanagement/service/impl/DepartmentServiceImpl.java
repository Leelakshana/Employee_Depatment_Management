package com.bookmanagement.employeedepartmentmanagement.service.impl;

import com.bookmanagement.employeedepartmentmanagement.dto.DepartmentRequestDto;
import com.bookmanagement.employeedepartmentmanagement.dto.DepartmentResponseDto;
import com.bookmanagement.employeedepartmentmanagement.entity.Department;
import com.bookmanagement.employeedepartmentmanagement.repository.DepartmentRepository;
import com.bookmanagement.employeedepartmentmanagement.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public DepartmentResponseDto saveDepartment(
            DepartmentRequestDto dto
    ) {

        Department department =
                new Department();

        department.setDepartmentName(
                dto.getDepartmentName()
        );

        department.setStatus(
                "ACTIVE"
        );

        Department savedDepartment =
                departmentRepository.save(
                        department
                );

        return convertToResponse(
                savedDepartment
        );
    }

    @Override
    public List<DepartmentResponseDto> getAllDepartments(
            int page,
            int size,
            String sortDirection
    ) {

        Sort sort =
                sortDirection.equalsIgnoreCase("desc")
                        ? Sort.by("departmentId").descending()
                        : Sort.by("departmentId").ascending();

        Pageable pageable =
                PageRequest.of(page - 1, size, sort);

        Page<Department> departmentPage =
                departmentRepository.findAll(pageable);

        List<DepartmentResponseDto> responseList =
                new ArrayList<>();

        for (Department department : departmentPage.getContent()) {

            responseList.add(
                    convertToResponse(department)
            );
        }

        return responseList;
    }

    @Override
    public DepartmentResponseDto getDepartmentById(
            Long id
    ) {

        Department department =
                departmentRepository.findById(id)
                        .orElse(null);

        if (department == null) {
            return null;
        }

        return convertToResponse(
                department
        );
    }

    @Override
    public DepartmentResponseDto updateDepartment(
            Long id,
            DepartmentRequestDto dto
    ) {

        Department department =
                departmentRepository.findById(id)
                        .orElse(null);

        if (department == null) {
            return null;
        }

        department.setDepartmentName(
                dto.getDepartmentName()
        );

        Department updatedDepartment =
                departmentRepository.save(
                        department
                );

        return convertToResponse(
                updatedDepartment
        );
    }

    @Override
    public String deleteDepartment(
            Long id
    ) {

        departmentRepository.deleteById(id);

        return "Department Deleted Successfully";
    }

    @Override
    public List<DepartmentResponseDto> searchDepartments(
            String keyword
    ) {

        List<DepartmentResponseDto> responseList =
                new ArrayList<>();

        try {

            Long departmentId =
                    Long.parseLong(keyword);

            Department department =
                    departmentRepository.findByDepartmentId(
                            departmentId
                    );

            if (department != null) {

                responseList.add(
                        convertToResponse(department)
                );
            }

        } catch (NumberFormatException e) {

            List<Department> departments =
                    departmentRepository.findByDepartmentNameContainingIgnoreCase(
                            keyword
                    );

            for (Department department : departments) {

                responseList.add(
                        convertToResponse(department)
                );
            }
        }

        return responseList;
    }

    @Override
    public String toggleDepartmentStatus(
            Long id
    ) {

        Department department =
                departmentRepository.findById(id)
                        .orElse(null);

        if (department == null) {
            return "Department Not Found";
        }

        if ("ACTIVE".equals(
                department.getStatus()
        )) {

            department.setStatus(
                    "INACTIVE"
            );

        } else {

            department.setStatus(
                    "ACTIVE"
            );
        }

        departmentRepository.save(
                department
        );

        return "Department Status Updated Successfully";
    }

    private DepartmentResponseDto convertToResponse(
            Department department
    ) {

        DepartmentResponseDto response =
                new DepartmentResponseDto();

        response.setDepartmentId(
                department.getDepartmentId()
        );

        response.setDepartmentName(
                department.getDepartmentName()
        );

        response.setStatus(
                department.getStatus()
        );

        return response;
    }
}