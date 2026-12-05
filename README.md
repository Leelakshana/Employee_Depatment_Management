Employee Department Management System
A full-stack application for managing employee and department information. The backend is built with Java 17, Spring Boot, Spring Data JPA, Spring Security, and MySQL. The frontend folder contains React source files.
Project Features
Employee Management
- Create, view, update, and delete employee records.
- Retrieve an employee by ID.
- View employees with pagination and sorting.
- Search employees by employee ID or employee name.
- View an employee profile using a username.
- Activate or deactivate an employee.
- Validate employee details such as name, email, phone number, salary, and department.
Department Management
- Create, view, update, and delete departments.
- Retrieve a department by ID.
- View departments with pagination and sorting.
- Search departments by keyword.
- Activate or deactivate a department.
User Authentication
- User registration.
- Login with username, password, and role.
- Employee user registration is associated with an existing employee record.
Technology Stack
Layer	Technology
Frontend	React.js (source files included in the ZIP)
Backend	Java 17, Spring Boot 4.1.0
REST API	Spring Web
ORM / Database access	Spring Data JPA, Hibernate
Database	MySQL
Security dependency	Spring Security
Validation	Jakarta Bean Validation
API documentation	Springdoc OpenAPI / Swagger UI
Build tool	Maven
Boilerplate reduction	Lombok


Project Structure
Employee Department Project/
├── employee-department-frontend/
│   └── project/
│       └── src/
│           ├── components/
│           │   └── DepartmentTable.jsx
│           ├── pages/
│           │   └── Employee/
│           │       ├── EditEmployee.jsx
│           │       └── EmployeeProfile.jsx
│           └── routes/
│               └── AppRoute.jsx
│
└── employee-department-management/
    ├── src/main/java/com/bookmanagement/employeedepartmentmanagement/
    │   ├── config/
    │   ├── controller/
    │   ├── dto/
    │   ├── entity/
    │   ├── exception/
    │   ├── repository/
    │   ├── service/
    │   └── EmployeeDepartmentManagementApplication.java
    ├── src/main/resources/
    │   └── application.properties
    └── pom.xml
Note: The uploaded ZIP contains only a small set of frontend source files; it does not include the usual React project files such as package.json and the complete application source. The frontend setup instructions therefore cannot be confirmed from this ZIP.

Prerequisites
Install the following before running the backend:
- JDK 17
- MySQL Server
- Maven (or use the included Maven Wrapper)
- IntelliJ IDEA or another Java IDE
- Postman or Swagger UI (optional, for API testing)
Database Configuration
1. Start MySQL.
2. Create the database:
CREATE DATABASE employee_db1;
3. Open:
employee-department-management/src/main/resources/application.properties
4. Configure your own MySQL username and password. Do not commit real database credentials to GitHub.
Example configuration:
spring.application.name=employee-department-management
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db1
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.servlet.multipart.enabled=true
spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB
The application is configured with spring.jpa.hibernate.ddl-auto=update, so Hibernate can update the schema based on the JPA entities when the application starts.

Database dump note: The ZIP also contains Dump20261205.sql, whose dump header identifies a different database (siwms_db). It is not identified as the Employee Department application's database, so do not import it as this project's database without checking its contents and confirming that it is intended.
Run the Backend
Option 1: IntelliJ IDEA
1. Open the employee-department-management folder in IntelliJ IDEA.
2. Make sure the project SDK is set to JDK 17.
3. Update the MySQL settings in application.properties.
4. Wait for Maven dependencies to finish downloading.
5. Run EmployeeDepartmentManagementApplication.java.
Option 2: Command Prompt
Navigate to the backend folder:
cd employee-department-management
On Windows, run:
mvnw.cmd spring-boot:run
If Maven is installed globally, you can use:
mvn spring-boot:run
The default Spring Boot port is 8080, unless it is changed in the application configuration.
API Endpoints
The backend controllers expose the following endpoints. Use the running backend's Swagger page to confirm request and response formats.
Authentication
Method	Endpoint	Purpose
POST	/auth/register	Register a user
POST	/auth/login	Login using username, password, and role


Employees
Method	Endpoint	Purpose
POST	/employees	Create an employee
GET	/employees	Get employees with pagination and sorting
GET	/employees/{id}	Get employee by ID
PUT	/employees/{id}	Update employee
DELETE	/employees/{id}	Delete employee
GET	/employees/profile/{username}	Get employee profile by username
GET	/employees/search?keyword=value	Search employees
PUT	/employees/status/{id}	Toggle employee status


Employee list query parameters:
- page — defaults to 1
- size — defaults to 5
- sortDirection — defaults to asc
Example:
GET http://localhost:8080/employees?page=1&size=5&sortDirection=asc
Departments
Method	Endpoint	Purpose
POST	/departments	Create a department
GET	/departments	Get departments with pagination and sorting
GET	/departments/{id}	Get department by ID
PUT	/departments/{id}	Update department
DELETE	/departments/{id}	Delete department
GET	/departments/search?keyword=value	Search departments
PUT	/departments/toggle-status/{id}	Toggle department status


Department list query parameters:
- page — defaults to 1
- size — defaults to 5
- sortDirection — defaults to asc
Example:
GET http://localhost:8080/departments?page=1&size=5&sortDirection=asc
Swagger API Documentation
After starting the backend, open:
http://localhost:8080/swagger-ui/index.html
OpenAPI JSON:
http://localhost:8080/v3/api-docs
Important Security Note
The current source code permits all HTTP requests in its security configuration, and the login controller compares the submitted password directly with the stored password. This is suitable only for understanding/testing the current implementation and is not production-ready authentication. Before deploying, implement password hashing, proper authentication/authorization, and restrict access to protected endpoints. Keep database credentials out of source control.
Current Archive Limitations
- The frontend folder in the supplied ZIP is incomplete and does not include package.json, so frontend installation and startup commands cannot be verified.
- The SQL dump is labelled for siwms_db, while the backend configuration points to employee_db1. Confirm the correct database backup before importing any SQL file.
