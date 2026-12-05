package com.bookmanagement.employeedepartmentmanagement.repository;

import com.bookmanagement.employeedepartmentmanagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    Department findByDepartmentName(String departmentName);

    List<Department> findByDepartmentNameContainingIgnoreCase(String departmentName);

    Department findByDepartmentId(Long departmentId);

}