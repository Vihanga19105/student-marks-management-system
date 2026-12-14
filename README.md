# Student Marks Management System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Java Swing](https://img.shields.io/badge/Java_Swing-5382A1?style=for-the-badge)
![JDBC](https://img.shields.io/badge/JDBC-007396?style=for-the-badge)

## Overview

Student Marks Management System is a Java-based desktop
application developed to manage student information and
academic marks efficiently.

The application provides a user-friendly graphical interface
using Java Swing and integrates with a MySQL database
through JDBC to perform CRUD operations.

This project demonstrates practical knowledge of Java,
object-oriented programming, database connectivity,
design patterns, and desktop application development.

## Features

- Add new student records
- Automatic student ID generation
- Search students by student ID
- Update student information and marks
- Delete student records
- View all student records in a table
- Reload student records
- Manage PRF and DBMS subject marks
- MySQL database integration
- Environment-based database password configuration

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| Java Swing | Graphical user interface |
| MySQL | Database management |
| JDBC | Database connectivity |
| Apache NetBeans | Development environment |
| Apache Ant | Build management |

## Programming Concepts Applied

- Object-Oriented Programming (OOP)
- Classes and Objects
- Encapsulation
- Constructors
- Singleton Design Pattern
- Arrays
- Exception Handling
- Event Handling
- JDBC Database Connectivity
- CRUD Operations

## CRUD Operations

| Operation | Functionality |
|---|---|
| Create | Add new student records |
| Read | Search and view student records |
| Update | Modify student details and marks |
| Delete | Remove student records |

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Apache NetBeans IDE
- MySQL Server
- MySQL Connector/J

### Database Setup

1. Start the MySQL server.
2. Execute the provided `database.sql` file.
3. Create an environment variable named `SMMS_DB_PASSWORD`.
4. Set its value to your local MySQL password.
5. Restart NetBeans after configuring the variable.

### Database Configuration

- Host: localhost
- Port: 3306
- Database: StudentDB
- Username: root

The database password is retrieved from an environment
variable instead of being hard-coded in the source code.

### Running the Application

1. Clone or download this repository.
2. Open the project in Apache NetBeans.
3. Configure the MySQL Connector/J library.
4. Complete the database configuration.
5. Build and run the application.

## Learning Outcomes

Through this project, I gained practical experience in:

- Developing Java desktop applications
- Applying object-oriented programming principles
- Implementing the Singleton design pattern
- Connecting Java applications to MySQL databases
- Performing CRUD operations using JDBC
- Handling application events and exceptions
- Managing database credentials using environment variables

## Future Improvements

- Enhanced input validation
- PreparedStatement for all database operations
- Student grade calculation
- Student performance reports
- Improved graphical user interface
- Automated testing

## Project Status

Completed as a Java desktop application learning project.
