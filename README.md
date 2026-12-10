# Campus Event API – Ascent Labs Bonus Task

**Internship:** Java Development Internship  
**Organization:** Ascent Labs  
**Submitted By:** Samiksha Santosh Singh

## Project Overview

Campus Event API is a REST API application developed using Java and Spring Boot. It allows users to create campus events, view all available events and register students for events.

## Technologies Used

- Java 21
- Spring Boot
- Maven
- Spring Web
- Jakarta Validation
- Postman
- Git and GitHub

## Features

- Create campus events.
- View all campus events.
- Register students for events.
- Automatic event ID generation.
- Input validation.
- Prevent duplicate registrations.
- Restrict registrations based on event capacity.
- Handle missing events and invalid requests.

## API Endpoints

### 1. Create Event

**Method:** POST

**URL:** `/api/events`

**Request Body:**

```json
{
  "title": "Java Hackathon",
  "description": "A coding competition for college students",
  "date": "2027-01-20",
  "venue": "College Auditorium",
  "capacity": 50
}
```

**Expected Status:** 201 Created

### 2. Get All Events

**Method:** GET

**URL:** `/api/events`

**Expected Status:** 200 OK

Returns a list of all campus events.

### 3. Register Student

**Method:** POST

**URL:** `/api/events/1/register`

**Request Body:**

```json
{
  "studentName": "Samiksha Singh"
}
```

**Expected Status:** 200 OK

## Error Handling

- 400 Bad Request – Invalid event or registration details.
- 404 Not Found – Event does not exist.
- 409 Conflict – Duplicate registration or event capacity reached.

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/samikshassingh27/AscentLabs_Java_BonusTask.git
```

2. Open the project folder.

3. Run the application using Maven:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

4. The application starts at:

`http://localhost:8080`

5. Use Postman to test the API endpoints.

## API Testing

All API endpoints were tested using Postman.

Test cases include:
- Creating an event.
- Retrieving all events.
- Registering a student.
- Registering for a non-existing event.
- Testing invalid event details.
- Preventing duplicate registrations.

## Screenshots

The `screenshots` folder contains API testing evidence.

## Postman Collection

The project includes an exported Postman collection containing the API requests and test cases.

## Storage

This project currently uses in-memory Java collections to store events and registrations. Data resets when the application restarts.

## Learning Outcomes

Through this project I learned the basics of Spring Boot, REST API development, HTTP methods, request and response handling, input validation and exception handling.

---

**Project:** Campus Event API  
**Internship Organization:** Ascent Labs