# Student Management REST API
 
A simple RESTful web application built with **Java 17**, **Spring Boot 3.3.5**, **Spring Web** and **Maven**. It supports basic CRUD (Create, Read, Update, Delete) operations on student records. Data is stored in memory using a `ConcurrentHashMap`, so no database is required.
 
## Features
 
- Add a student
- View all students
- View a student by ID
- Update a student
- Delete a student
 
## Student Fields
 
| Field        | Type   | Example               |
|--------------|--------|-----------------------|
| `id`         | int    | `24057`               |
| `name`       | String | `shahariar`           |
| `email`      | String | `shahariar@gmail.com` |
| `department` | String | `ICT`                 |
| `semester`   | String | `5th`                 |
 
## API Endpoints
 
| Method | Endpoint             | Description       | Success Status |
|--------|----------------------|-------------------|----------------|
| POST   | `/api/students`      | Add a student     | 201 Created    |
| GET    | `/api/students`      | Get all students  | 200 OK         |
| GET    | `/api/students/{id}` | Get student by ID | 200 OK         |
| PUT    | `/api/students/{id}` | Update student    | 200 OK         |
| DELETE | `/api/students/{id}` | Delete student    | 204 No Content |
 
Error responses:
 
- `404 Not Found`: the student ID does not exist (GET, PUT, DELETE).
- `409 Conflict`: a student with the same ID already exists (POST).
 
## Sample Request
 
**POST** `/api/students`
 
```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```
 
**Response (201 Created)**
 
```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```
 
## Project Structure
 
```
student-management/
├── pom.xml
├── README.md
├── screenshots/
│   ├── 1-post.png
│   ├── 2-get-all.png
│   ├── 3-get-by-id.png
│   ├── 4-put.png
│   └── 5-delete.png
└── src/main/java/com/example/studentapi/
    ├── StudentApiApplication.java      # Main Spring Boot class
    ├── model/
    │   └── Student.java                # Student record (model)
    └── controller/
        └── StudentController.java      # REST controller with CRUD endpoints
```
 
## Requirements
 
- JDK 17 or newer
- Maven 3.6 or newer
 
## How to Run
 
From the project folder (the one containing `pom.xml`):
 
```bash
mvn spring-boot:run
```
 
The server starts at `http://localhost:8080`. Stop it with `Ctrl+C`.
 
## Testing with Postman
 
Use these requests after starting the application:
 
| # | Method | URL                                        | Body                        |
|---|--------|--------------------------------------------|-----------------------------|
| 1 | POST   | `http://localhost:8080/api/students`       | Raw JSON with student data  |
| 2 | GET    | `http://localhost:8080/api/students`       | None                        |
| 3 | GET    | `http://localhost:8080/api/students/24057` | None                        |
| 4 | PUT    | `http://localhost:8080/api/students/24057` | Raw JSON with updated data  |
| 5 | DELETE | `http://localhost:8080/api/students/24057` | None                        |
 
### Screenshots
 
**1. POST: Add a student (201 Created)**
 
<img width="959" height="496" alt="Screenshot 2026-12-11 115751" src="https://github.com/user-attachments/assets/d7f41494-a2ce-4ad6-a242-0a711f6ff7f4" />

 
**2. GET: All students (200 OK)**
 
<img width="957" height="500" alt="Screenshot 2026-12-11 115908" src="https://github.com/user-attachments/assets/6a155592-c9b0-48ba-98cb-56d15bdafe46" />

 
**3. GET: Student by ID (200 OK)**
 
<img width="959" height="505" alt="Screenshot 2026-12-11 120007" src="https://github.com/user-attachments/assets/b9679a9d-ee65-4144-8d07-5d76723e4c5f" />

 
**4. PUT: Update a student (200 OK)**
 
<img width="959" height="504" alt="Screenshot 2026-12-11 120136" src="https://github.com/user-attachments/assets/22c68e2d-db62-4390-bea4-7a08563ffa04" />

 
**5. DELETE: Remove a student (204 No Content)**
 
<img width="956" height="501" alt="Screenshot 2026-12-11 120210" src="https://github.com/user-attachments/assets/3a9c37a4-e601-421b-ac17-142829a289d7" />


##  Assignment PDF
[report.pdf](https://github.com/user-attachments/files/36199699/report.pdf)

 
## Notes
 
- Data is stored in memory only. Restarting the application clears all students.
 
## Author
 
Al-Shahariar (ID: IT-24057), Department of ICT, Mawlana Bhashani Science and Technology University (MBSTU)
 
