package com.bookmanagement.employeedepartmentmanagement;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "Employee Department Management API",
                version = "1.0",
                description = "Employee Department Management System using Spring Boot, JPA, MySQL, CRUD Operations, Validations, One-to-Many and Many-to-One Mapping.",
                contact = @Contact(
                        name = "Ilogitek",
                        url = "Ilogitek.com"
                ),
                license = @License(
                        name = "Open Source License",
                        url = "Ilogitek.com"
                )
        )
)

@SecurityScheme(
        name = "basicAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "basic"
)
public class EmployeeDepartmentManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeDepartmentManagementApplication.class, args);
    }
}