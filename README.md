# BuildTrack Backend
### Construction Project Management System

A RESTful backend application for BuildTrack, a construction project management system. It provides the server-side functionality for authentication, user account management, and communication with the frontend application.

---
![BuildTrack Dashboard](dashboard.png)
## Overview

The BuildTrack backend is developed using Java and Spring Boot. It exposes REST APIs that allow the frontend to interact with application services and manage user-related operations.

The authentication flow uses server-side sessions and cookies to maintain the authenticated user's state.

## Technologies Used

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL
- RESTful APIs
- Maven

## Features

### Authentication
- User registration
- User login using session-based authentication
- Retrieve the currently authenticated user
- User logout
- Session invalidation on logout

### Profile Management
- Retrieve the current user's profile
- Update profile information
- Change password
- Validate the current password before allowing a password change
- Reject a password change when the new password matches the current password

### Security and Error Handling
- Spring Security integration
- Session-based authentication using cookies
- Clear the security context when logging out
- Global exception handling
- Validation error handling
- Data integrity error handling

## Authentication Flow

BuildTrack uses session-based authentication rather than storing authentication tokens in browser local storage.

After a successful login, the server maintains the authenticated session and the browser sends the session cookie with subsequent requests.

When the user logs out, the session is invalidated and the security context is cleared. Requests to protected endpoints then require authentication again.


## Database

BuildTrack uses **MySQL** for persistent data storage.

Before running the application, configure the database connection in the Spring Boot configuration using your local MySQL database details.

Do not commit database passwords, API keys, or other secrets to the repository.

## Getting Started

### Prerequisites

Make sure you have installed:

- Java (JDK)
- Maven
- MySQL
- Git

### Installation

1. Clone the repository:

```bash
git clone https://github.com/tasneim20/BuildTrakBakEnd.git
```

2. Navigate to the project directory:

```bash
cd BuildTrakBakEnd
```

3. Create a MySQL database for the application.

4. Configure the database connection in your local Spring Boot configuration. Keep credentials and other sensitive values out of version control.

5. Run the application using Maven:

```bash
./mvnw spring-boot:run
```

On Windows, use:

```powershell
mvnw.cmd spring-boot:run
```

If the project does not include the Maven Wrapper, run:

```bash
mvn spring-boot:run
```

## Frontend

BuildTrack has a separate Angular frontend:

[BuildTrack Frontend](https://github.com/tasneim20/BuildTrakProject)

## Author

**Tasneim Khlifat**

- GitHub: [tasneim20](https://github.com/tasneim20)
- Portfolio: [tasneim20.github.io](https://tasneim20.github.io)

---

*BuildTrack – Organizing Projects, Tracking Progress.*
