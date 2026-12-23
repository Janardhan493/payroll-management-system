# Payroll Management System

A console-based payroll management project built with Java, JDBC, MySQL, and Maven. It demonstrates employee and salary record management, payroll calculations, payment status updates, and payslip output.

## Features

- Add, list, find, and delete employee records.
- Add and view salary details.
- Generate payroll records.
- Calculate gross salary, tax, deductions, and net salary.
- View payroll records and update payment status.
- Generate an employee payslip.

## Technology

- Java 17
- JDBC and MySQL Connector/J
- MySQL
- Maven
- JUnit 5 dependencies

## Project structure

```text
src/main/java/com/payroll/
├── PayrollApplication.java  # Application entry point
├── DBConnection.java        # JDBC connection
├── Employee.java
├── EmployeeDAO.java
├── Salary.java
├── SalaryDAO.java
├── Payroll.java
├── PayrollDAO.java
└── PayslipService.java
```

## Database setup

Create the database:

```sql
CREATE DATABASE payroll_management;
```

Create the `employees`, `salaries`, and `payroll` tables using the schema below:

```sql
USE payroll_management;

CREATE TABLE employees (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    employee_code VARCHAR(20) NOT NULL UNIQUE,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    department VARCHAR(50),
    designation VARCHAR(50),
    joining_date DATE NOT NULL,
    employment_status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE salaries (
    salary_id INT PRIMARY KEY AUTO_INCREMENT,
    employee_id INT NOT NULL,
    basic_salary DECIMAL(10,2) NOT NULL,
    hra DECIMAL(10,2) DEFAULT 0.00,
    allowances DECIMAL(10,2) DEFAULT 0.00,
    deductions DECIMAL(10,2) DEFAULT 0.00,
    effective_from DATE NOT NULL,
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id) ON DELETE CASCADE
);

CREATE TABLE payroll (
    payroll_id INT PRIMARY KEY AUTO_INCREMENT,
    employee_id INT NOT NULL,
    salary_id INT NOT NULL,
    payroll_month INT NOT NULL,
    payroll_year INT NOT NULL,
    gross_salary DECIMAL(10,2) NOT NULL,
    tax_amount DECIMAL(10,2) DEFAULT 0.00,
    total_deductions DECIMAL(10,2) DEFAULT 0.00,
    net_salary DECIMAL(10,2) NOT NULL,
    payment_status VARCHAR(20) DEFAULT 'PENDING',
    generated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id),
    FOREIGN KEY (salary_id) REFERENCES salaries(salary_id),
    UNIQUE (employee_id, payroll_month, payroll_year)
);
```

## Configure database credentials

The application reads these environment variables:

- `DB_URL` (optional; defaults to `jdbc:mysql://localhost:3306/payroll_management`)
- `DB_USERNAME` (required)
- `DB_PASSWORD` (required)

PowerShell (current terminal only):

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/payroll_management"
$env:DB_USERNAME = "your_mysql_username"
$env:DB_PASSWORD = "your_mysql_password"
```

Never commit real database credentials.

## Build and run

From the repository root:

```powershell
mvn clean compile
mvn exec:java "-Dexec.mainClass=com.payroll.PayrollApplication"
```

The main class is `com.payroll.PayrollApplication`.

## Payroll calculation

The current implementation uses the following calculation approach:

- Gross salary = basic salary + HRA + allowances
- Tax = 10% of gross salary
- Total deductions = existing deductions + tax
- Net salary = gross salary - total deductions

The 10% tax is a simplified project rule, not a representation of current statutory payroll tax calculations.

## Learning topics demonstrated

- Java classes, objects, encapsulation, and separation of responsibilities
- JDBC `Connection`, `PreparedStatement`, and `ResultSet`
- DAO-style data access
- SQL CRUD operations and relational foreign keys
- Maven-based dependency management

## Author

Janardhan — [GitHub](https://github.com/Janardhan493)
