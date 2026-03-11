# Spring Boot Student Management CRUD API

This project is a **RESTful CRUD API** built using **Spring Boot** to manage student data.
It allows users to create, read, update, delete, and search student records.

---

## Technologies Used

* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Postman (for API testing)

---

## Features

* Save Student
* Get All Students
* Find Student by ID
* Find Student by Name
* Update Student
* Delete Student

---

## API Endpoints

| Method | Endpoint                | Description          |
| ------ | ----------------------- | -------------------- |
| POST   | `/students/save`        | Create new student   |
| GET    | `/students/all`         | Get all students     |
| GET    | `/students/{id}`        | Get student by ID    |
| GET    | `/students/name/{name}` | Find student by name |
| PUT    | `/students/update/{id}` | Update student       |
| DELETE | `/students/delete/{id}` | Delete student       |

---

## Example Request (JSON)

```json
{
  "name": "Bhanu",
  "email": "bhanu@gmail.com",
  "mobile": "9876543210",
  "section": "A"
}
```

---

## Project Structure

```
src
 ├── controller
 ├── entity
 ├── repository
 ├── service
 └── resources
```

---

## Author

**Lingampalli Bhanu**
