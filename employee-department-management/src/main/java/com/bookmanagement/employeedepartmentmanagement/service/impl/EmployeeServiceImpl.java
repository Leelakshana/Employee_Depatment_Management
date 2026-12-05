package com.bookmanagement.employeedepartmentmanagement.service.impl;

import com.bookmanagement.employeedepartmentmanagement.dto.EmployeeRequestDto;
import com.bookmanagement.employeedepartmentmanagement.dto.EmployeeResponseDto;
import com.bookmanagement.employeedepartmentmanagement.entity.Department;
import com.bookmanagement.employeedepartmentmanagement.entity.Employee;
import com.bookmanagement.employeedepartmentmanagement.repository.DepartmentRepository;
import com.bookmanagement.employeedepartmentmanagement.repository.EmployeeRepository;
import com.bookmanagement.employeedepartmentmanagement.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public EmployeeResponseDto saveEmployee(EmployeeRequestDto dto) {

        Employee existingEmployee =
                employeeRepository.findByEmailId(dto.getEmailId());

        if (existingEmployee != null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email Already Exists"
            );
        }

        Department department =
                departmentRepository.findById(dto.getDepartmentId())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Department Not Found"
                                )
                        );

        Employee employee = new Employee();

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmailId(dto.getEmailId());
        employee.setPhoneNumber(dto.getPhoneNumber());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(department);
        employee.setStatus("ACTIVE");

        Employee savedEmployee =
                employeeRepository.save(employee);

        return convertToResponse(savedEmployee);
    }

    @Override
    public List<EmployeeResponseDto> getAllEmployees(
            int page,
            int size,
            String sortDirection
    ) {

        Sort sort =
                sortDirection.equalsIgnoreCase("asc")
                        ? Sort.by("employeeId").ascending()
                        : Sort.by("employeeId").descending();

        Pageable pageable =
                PageRequest.of(
                        page - 1,
                        size,
                        sort
                );

        Page<Employee> employeePage =
                employeeRepository.findAll(pageable);

        List<EmployeeResponseDto> responseList =
                new ArrayList<>();

        for (Employee employee : employeePage.getContent()) {
            responseList.add(
                    convertToResponse(employee)
            );
        }

        return responseList;
    }

    @Override
    public EmployeeResponseDto getEmployeeById(Long id) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElse(null);

        if (employee == null) {
            return null;
        }

        return convertToResponse(employee);
    }

    @Override
    public EmployeeResponseDto updateEmployee(
            Long id,
            EmployeeRequestDto dto
    ) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElse(null);

        if (employee == null) {
            return null;
        }

        Department department =
                departmentRepository.findById(dto.getDepartmentId())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Department Not Found"
                                )
                        );

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmailId(dto.getEmailId());
        employee.setPhoneNumber(dto.getPhoneNumber());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(department);

        Employee updatedEmployee =
                employeeRepository.save(employee);

        return convertToResponse(updatedEmployee);
    }

    @Override
    public String deleteEmployee(Long id) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElse(null);

        if (employee == null) {
            return "Employee Not Found";
        }

        employeeRepository.delete(employee);

        return "Employee Deleted Successfully";
    }

    @Override
    public EmployeeResponseDto getEmployeeProfile(
            String username
    ) {

        Employee employee =
                employeeRepository.findByEmailId(username);

        if (employee == null) {

            List<Employee> employees =
                    employeeRepository
                            .findByFirstNameContainingIgnoreCase(
                                    username
                            );

            if (!employees.isEmpty()) {
                employee = employees.get(0);
            }
        }

        if (employee == null) {
            return null;
        }

        return convertToResponse(employee);
    }

    @Override
    public List<EmployeeResponseDto> searchEmployees(
            String keyword
    ) {

        List<EmployeeResponseDto> responseList =
                new ArrayList<>();

        try {

            Long employeeId =
                    Long.parseLong(keyword);

            Employee employee =
                    employeeRepository.findByEmployeeId(employeeId);

            if (employee != null) {
                responseList.add(
                        convertToResponse(employee)
                );
            }

        } catch (NumberFormatException e) {

            List<Employee> employees =
                    employeeRepository
                            .findByFirstNameContainingIgnoreCase(
                                    keyword
                            );

            for (Employee employee : employees) {
                responseList.add(
                        convertToResponse(employee)
                );
            }
        }

        return responseList;
    }

    @Override
    public String toggleEmployeeStatus(Long id) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElse(null);

        if (employee == null) {
            return "Employee Not Found";
        }

        if ("ACTIVE".equalsIgnoreCase(employee.getStatus())) {
            employee.setStatus("INACTIVE");
        } else {
            employee.setStatus("ACTIVE");
        }

        employeeRepository.save(employee);

        return "Employee Status Updated Successfully";
    }

    private EmployeeResponseDto convertToResponse(
            Employee employee
    ) {

        EmployeeResponseDto response =
                new EmployeeResponseDto();

        response.setEmployeeId(
                employee.getEmployeeId()
        );

        response.setFirstName(
                employee.getFirstName()
        );

        response.setLastName(
                employee.getLastName()
        );

        response.setEmailId(
                employee.getEmailId()
        );

        response.setPhoneNumber(
                employee.getPhoneNumber()
        );

        response.setSalary(
                employee.getSalary()
        );

        if (employee.getDepartment() != null) {

            response.setDepartmentId(
                    employee.getDepartment()
                            .getDepartmentId()
            );

            response.setDepartmentName(
                    employee.getDepartment()
                            .getDepartmentName()
            );

        } else {

            response.setDepartmentId(null);
            response.setDepartmentName(null);
        }

        response.setStatus(
                employee.getStatus()
        );

        return response;
    }
}