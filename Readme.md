# AuthDemo Project

## Overview
AuthDemo is a Spring Boot-based authentication and authorization project. It provides secure endpoints for user registration, login, and access control. The project uses Spring Security for authentication and role-based access control, along with a database for user management.

## Features
- **User Registration**: Allows users to sign up with a unique username and password.
- **User Login**: Authenticates users and provides access to secure endpoints.
- **Public Endpoints**: Accessible to all users without authentication.
- **Secure Endpoints**: Restricted to authenticated users.
- **Event Management**: Example endpoint returning event details.

## Technologies Used
- **Java**: Programming language.
- **Spring Boot**: Framework for building the application.
- **Spring Security**: For authentication and authorization.
- **Hibernate**: ORM for database interaction.
- **Maven**: Dependency management and build tool.
- **H2 Database**: In-memory database for development and testing.

## Endpoints
### Public Endpoints
- `GET /api/public`: Returns a message accessible to everyone.
- `POST /auth/signup`: Registers a new user.

### Secure Endpoints
- `GET /api/secure`: Accessible only to authenticated users.
- `GET /api/event`: Returns event details for authenticated users.

## Setup Instructions
1. **Clone the Repository**:
   ```bash
   git clone <repository-url>
   cd authDemo
   ```

2. **Build the Project**:
   ```bash
   mvn clean install
   ```

3. **Run the Application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Access the Application**:
    - Public endpoint: `http://localhost:8080/api/public`
    - Secure endpoint: `http://localhost:8080/api/secure`

## Example Request
### User Signup
**Endpoint**: `POST /auth/signup`  
**Request Body**:
```json
{
  "username": "testuser",
  "password": "testpassword"
}
```

**Response**:
```json
{
  "id": 1,
  "username": "testuser"
}
```

## Project Structure
- `src/main/java/com/adityacode/authDemo/controller`: Contains REST controllers.
- `src/main/java/com/adityacode/authDemo/dto`: Data Transfer Objects (DTOs).
- `src/main/java/com/adityacode/authDemo/entity`: Entity classes for database interaction.
- `src/main/java/com/adityacode/authDemo/service`: Service layer for business logic.
- `src/main/resources`: Configuration files and static resources.

## License
This project is licensed under the MIT License.