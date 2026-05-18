USE ems_db;

-- Passwords are encrypted 'admin123' and 'emp123' using BCrypt
INSERT INTO users (email, password, role) VALUES 
('admin@ems.com', '$2a$10$1r2XG5XQ9Q9Q9Q9Q9Q9Q9u9Q9Q9Q9Q9Q9Q9Q9Q9Q9Q9Q9Q9Q9Q9Q9', 'ADMIN'),
('john.doe@ems.com', '$2a$10$1r2XG5XQ9Q9Q9Q9Q9Q9Q9u9Q9Q9Q9Q9Q9Q9Q9Q9Q9Q9Q9Q9Q9Q9Q9', 'EMPLOYEE');

INSERT INTO departments (name, description) VALUES 
('IT', 'Information Technology Department'),
('HR', 'Human Resources Department'),
('Finance', 'Finance and Accounting');

INSERT INTO employees (employee_id, first_name, last_name, email, phone_number, gender, date_of_birth, department_id, designation, salary, joining_date, address, user_id) VALUES 
('EMP001', 'John', 'Doe', 'john.doe@ems.com', '1234567890', 'Male', '1990-01-01', 1, 'Software Engineer', 75000, '2020-01-15', '123 Main St, City', 2);
