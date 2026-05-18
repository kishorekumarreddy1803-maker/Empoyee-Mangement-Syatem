# Employee Management System

A full-stack Employee Management System built with Spring Boot and Vanilla Web Technologies (HTML, CSS, JS).

## Prerequisites
- Java 17 or higher
- MySQL Server 8+
- Maven 3.8+ (or use the provided IDE integration)

## Backend Setup
1. Create a MySQL database named `ems_db`.
2. Update the database credentials in `src/main/resources/application.properties` if needed.
3. You can optionally run the SQL scripts in the `database` folder, but Spring Data JPA (`ddl-auto=update`) will automatically create the tables and the `AuthService` will insert a default Admin user upon first boot.
4. Run the application from your IDE (e.g. IntelliJ or Eclipse) or use maven: `mvn spring-boot:run`.
5. The application will start on `http://localhost:8080`.
6. Swagger UI is available at `http://localhost:8080/swagger-ui.html`.

## Frontend Setup
1. The frontend files are served directly from the Spring Boot backend (`src/main/resources/static`).
2. Open your browser and navigate to `http://localhost:8080/index.html`.

## Default Credentials
**Admin Login:**
- Email: `admin@ems.com`
- Password: `admin123`

## Features
- JWT Authentication & BCrypt Password Encryption
- Role-based Access Control (Admin, Employee)
- Full CRUD for Employees and Departments
- Pagination, Sorting, and Searching support
- Dashboard with Charts & Statistics
- Export to PDF and Excel
- Profile image upload
- Responsive and Professional UI (White, Dark blue, Light gray theme)
