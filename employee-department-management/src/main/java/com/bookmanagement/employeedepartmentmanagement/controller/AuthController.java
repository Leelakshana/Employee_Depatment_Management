package com.bookmanagement.employeedepartmentmanagement.controller;

import com.bookmanagement.employeedepartmentmanagement.dto.LoginRequestDto;
import com.bookmanagement.employeedepartmentmanagement.dto.LoginResponseDto;
import com.bookmanagement.employeedepartmentmanagement.dto.RegisterRequestDto;
import com.bookmanagement.employeedepartmentmanagement.entity.Employee;
import com.bookmanagement.employeedepartmentmanagement.entity.User;
import com.bookmanagement.employeedepartmentmanagement.repository.EmployeeRepository;
import com.bookmanagement.employeedepartmentmanagement.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @PostMapping("/register")
    public String registerUser(
            @Valid @RequestBody RegisterRequestDto requestDto
    ) {

        if (userRepository
                .findByUsername(requestDto.getUsername())
                .isPresent()) {

            return "Username already exists";
        }

        User user = new User();

        user.setUsername(
                requestDto.getUsername()
        );

        user.setPassword(
                requestDto.getPassword()
        );

        user.setRole(
                requestDto.getRole()
        );

        if ("EMPLOYEE".equalsIgnoreCase(
                requestDto.getRole()
        )) {

            List<Employee> employees =
                    employeeRepository
                            .findByFirstNameContainingIgnoreCase(
                                    requestDto.getUsername()
                            );

            if (employees.isEmpty()) {
                return "Employee not found. Please create employee first.";
            }

            Employee employee = employees.get(0);

            user.setEmployeeId(
                    employee.getEmployeeId()
            );
        }

        userRepository.save(user);

        return "User Registered Successfully";
    }

    @PostMapping("/login")
    public Object loginUser(
            @Valid @RequestBody LoginRequestDto requestDto
    ) {

        if (requestDto.getRole() == null
                || requestDto.getRole().isBlank()) {

            return "Role is mandatory";
        }

        User user =
                userRepository
                        .findByUsername(
                                requestDto.getUsername()
                        )
                        .orElse(null);

        if (user == null) {
            return "Username is wrong";
        }

        if (!user.getPassword()
                .equals(requestDto.getPassword())) {

            return "Password is wrong";
        }

        if (!user.getRole()
                .equalsIgnoreCase(
                        requestDto.getRole()
                )) {

            return "Role is wrong";
        }

        return new LoginResponseDto(
                user.getUsername(),
                user.getRole(),
                user.getEmployeeId()
        );
    }
}