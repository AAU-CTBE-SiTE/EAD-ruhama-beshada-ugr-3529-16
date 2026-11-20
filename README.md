# Student Management REST API

## Project Overview
A Spring Boot RESTful CRUD API for managing student records. The application allows users to create, retrieve, update, and delete student information stored in a MySQL database.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Lombok

## Features
- Create a student
- Retrieve all students
- Retrieve a student by ID
- Update student information
- Delete a student

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Create a student |
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |

## Database
- Database: `student_db`
- Table: `student`
- Primary Key: `id` (Auto-generated)

## AI Development History
AI assistance was used as a learning and development support tool throughout this project, helping with explanations, implementation guidance, debugging, and understanding Spring Boot concepts.

[View AI Development History (Claude)](https://claude.ai/share/8f2d6de0-b208-4a9f-a858-26ac186e4d93)

## How to Run

1. Configure your MySQL credentials in `application.properties`.
2. Create the `student_db` database.
3. Run the application using:

```bash
./mvnw spring-boot:run
```

For Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```
