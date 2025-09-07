# PhoneBook Application

## Description
It's A WebApplication used to store your contacts.

## Features
*   User authentication (registration, login)
*   Contact management (add, view, edit, delete contacts)
*   Search and filter contacts

## Technologies Used
*   **Backend:** Java, Spring Boot, Hibernate/ORM
*   **Build Tool:** Maven
*   **Database:** (MySql)
*   **Security:** Spring Security, JWT
*   **Mapping:** MapStruct
*   **Frontend** React.js 

## Setup and Installation

### Prerequisites
*   Java Development Kit (JDK) 17 or higher
*   Maven 3.x
*   MySql 8.0

### Steps to Run Locally

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/your-username/PhoneBook.git
    cd PhoneBook
    ```

2.  **Configure the application:**
    *   Open `src/main/resources/application.properties`.
    *   Configure your database connection settings (e.g., H2, PostgreSQL, MySQL).
        ```properties
        # Example for H2 (in-memory or file-based)
        spring.datasource.url=jdbc:h2:mem:phonebookdb
        spring.datasource.driverClassName=org.h2.Driver
        spring.datasource.username=sa
        spring.datasource.password=
        spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
        spring.h2.console.enabled=true

        # Example for PostgreSQL
        # spring.datasource.url=jdbc:postgresql://localhost:5432/phonebookdb
        # spring.datasource.username=your_db_user
        # spring.datasource.password=your_db_password
        # spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
        ```
    *   (Add any other necessary configurations, e.g., JWT secret in `application.properties` or environment variables)

3.  **Build the project:**
    ```bash
    mvn clean install
    ```

4.  **Run the application:**
    ```bash
    mvn spring-boot:run
    ```
    The application will typically start on `http://localhost:8080`.

## Usage

### API Endpoints
(Assuming this is a REST API. Adjust if it's a different type of application.)

*   **Authentication:**
    *   `POST /api/auth/register` - Register a new user
    *   `POST /api/auth/login` - Authenticate user and get JWT token
*   **User Management:**
    *   `GET /api/users/{id}` - Get user details (requires authentication)
    *   `PUT /api/users/{id}` - Update user details (requires authentication)
*   **Contact Management:**
    *   `GET /api/contacts` - Get all contacts for the authenticated user
    *   `POST /api/contacts` - Add a new contact
    *   `GET /api/contacts/{id}` - Get a specific contact
    *   `PUT /api/contacts/{id}` - Update a specific contact
    *   `DELETE /api/contacts/{id}` - Delete a specific contact

