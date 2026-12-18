
# Student Course Management REST API

## Technologies
- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

## Features
- Add, view, update and delete students.
- Add, view, update and delete courses.
- One-to-Many and Many-to-One relationships.
- Custom JPA queries.
- Input validation using Jakarta Validation.

## API Endpoints
- POST /api/students
- GET /api/students
- PUT /api/students/{id}
- DELETE /api/students/{id}
- POST /api/courses
- GET /api/courses
- PUT /api/courses/{id}
- DELETE /api/courses/{id}

## Run Project
1. Create the student_management database.
2. Configure MySQL credentials.
3. Run mvn spring-boot:run.
4. Test APIs using Postman.
