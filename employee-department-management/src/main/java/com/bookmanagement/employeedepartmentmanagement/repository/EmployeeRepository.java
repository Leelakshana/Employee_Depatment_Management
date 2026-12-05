package com.bookmanagement.employeedepartmentmanagement.repository;

import com.bookmanagement.employeedepartmentmanagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

    Employee findByEmailId(String emailId);

    Employee findByEmployeeId(Long employeeId);

    List<Employee> findByFirstNameContainingIgnoreCase(
            String firstName
    );
}