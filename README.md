# Employee Management System

A secure Employee Management System built using Spring Boot that provides employee registration, authentication, and profile management using JWT (JSON Web Token).

## Features

- Employee Registration
- Employee Login
- JWT Authentication
- BCrypt Password Encryption
- Get Employee Profile
- Update Employee Profile
- Change Password
- Spring Security Integration
- Input Validation
- PostgreSQL Database Integration

## Technologies Used

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA (Hibernate)
- PostgreSQL
- JWT (JSON Web Token)
- Gradle
- IntelliJ IDEA
- Postman

## Project Structure

```
src
├── Controller
├── Service
├── Repository
├── Entity
├── DTO
├── JWT
├── Config
└── Exception
```

## API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/register` | Register Employee |
| POST | `/api/login` | Login Employee |
| GET | `/api/profile` | Get Employee Profile |
| PUT | `/api/update` | Update Employee Profile |
| PUT | `/api/updatepassword` | Change Password |

## Authentication

Protected APIs require a JWT token.

Example:

```
Authorization: Bearer <your_jwt_token>
```

## Database

Database: PostgreSQL

Update the database configuration inside:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/Employee
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## How to Run

1. Clone the repository

```bash
git clone https://github.com/bhanu-0910/Employee-Management-System.git
```

2. Open the project in IntelliJ IDEA.

3. Configure PostgreSQL.

4. Run the Spring Boot application.

5. Test APIs using Postman.

## Future Enhancements

- Role Based Authentication (Admin/User)
- Department Management
- Employee CRUD
- File Upload
- Email Verification
- Forgot Password
- Refresh Token Authentication

## Author

**Bhanu Prakash**

GitHub: https://github.com/bhanu-0910
