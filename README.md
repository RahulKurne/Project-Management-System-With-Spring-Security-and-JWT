# Project-Management-System-With-Spring-Security-and-JWT



Task:

■ Problem Statement

Build a Mini Project Management REST APIs where users can create projects and manage tasks under those projects.

■ Core Features

•

User Management: - Users should be able to register and log in. - Each user can have multiple projects. - Authentication required using JWT or Spring Security Basic Auth.

•

Projects: - A project has id, name, description, createdAt, updatedAt. - A user can create, view, update, or delete their own projects.

•

Tasks: - A task belongs to a project. - Fields: id, title, description, status (PENDING, IN\_PROGRESS, COMPLETED), priority (LOW, MEDIUM, HIGH), dueDate, createdAt, updatedAt. - Features: add, update, list (with filters), delete tasks.

•

Search \& Sorting: - Search tasks across all projects of a user by title/description. - Sorting by dueDate or priority.

■Technical Requirements

•

Spring Boot 3.x (Java 17+).

•

Spring Data JPA with H2/Postgres/MySQL.

•

Spring Security with JWT for authentication \& authorization.

•

Validation on all required fields.

•

Exception handling with proper error messages + HTTP codes.

■ Bonus (Optional)

•

Containerize the app with Docker.

■ Submission Guidelines

•

Share code via GitHub repo / zip file.

•

Include README.md with setup instructions, endpoints, DB schema.

•

Optional: Postman collection.



=====================================================================================================

Request Curl Body:

curl --location 'http://localhost:8080/user/register' \\

--header 'Content-Type: application/json' \\

--header 'Cookie: JSESSIONID=4D177B021AD3BF083B08CBB265A62DF1' \\

--data-raw '{

&nbsp;   "uname": "Rahul",

&nbsp;   "email": "rahulrkurne@gmail.com",

&nbsp;   "password": "rahul@123"

}'

========================================================================

Database : MySQL

