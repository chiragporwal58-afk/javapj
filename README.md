# Task Management System

## Overview

A comprehensive **Task Management System** built in Java that demonstrates advanced Java programming concepts including Object-Oriented Programming (OOP), Collections Framework, Stream API, NIO2 File I/O, JDBC database operations, and Multithreading/Concurrency.

This project serves as a complete implementation showcasing:
- **OOP Concepts**: Inheritance, Polymorphism, Method Overloading, Method Overriding, Encapsulation
- **Collections**: Map, List, Iterator usage
- **Stream API**: Advanced stream operations with NIO2
- **File I/O**: NIO2 Path interface and file operations
- **JDBC**: Database connectivity, CRUD operations, PreparedStatement
- **Multithreading**: ExecutorService, Callable, Future, Concurrent collections
- **Exception Handling**: Custom exceptions, try-catch blocks

## Features

### Core Functionality
1. **Task CRUD Operations**
   - Create new tasks with title, description, priority, and assignment
   - Read/view tasks by ID or retrieve all tasks
   - Update existing tasks
   - Delete tasks

2. **Task Filtering & Search**
   - Filter tasks by status (PENDING, IN_PROGRESS, COMPLETED, CANCELLED)
   - Filter tasks by priority (LOW, MEDIUM, HIGH, URGENT)
   - View high-priority pending tasks
   - Task statistics and analytics

3. **Dual Storage Support**
   - **File-based storage**: Using NIO2 for file operations
   - **Database storage**: Using JDBC with H2 in-memory database

4. **Concurrent Processing**
   - Multithreaded task processing
   - Scheduled periodic updates
   - Thread-safe operations

## Technologies & Tools Used

- **Java 11**
- **Maven** (Build tool)
- **H2 Database** (In-memory database for JDBC)
- **Java NIO2** (File operations)
- **JDBC API** (Database connectivity)
- **Java Collections Framework**
- **Java Stream API**
- **Java Concurrency API**

## Project Structure

```
javapj/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── taskmanager/
│                   ├── Main.java                 # Main application entry point
│                   ├── model/
│                   │   ├── Task.java             # Task entity class
│                   │   ├── TaskPriority.java    # Priority enum
│                   │   └── TaskStatus.java      # Status enum
│                   ├── dao/
│                   │   ├── TaskDAO.java          # DAO interface
│                   │   ├── FileTaskDAO.java      # File-based implementation
│                   │   └── DatabaseTaskDAO.java # Database implementation
│                   ├── service/
│                   │   └── TaskService.java     # Business logic layer
│                   ├── util/
│                   │   ├── DatabaseUtil.java    # JDBC utility
│                   │   └── FileUtil.java        # File utility
│                   ├── thread/
│                   │   ├── TaskProcessor.java  # Callable task processor
│                   │   └── TaskScheduler.java   # Thread scheduler
│                   └── exception/
│                       ├── TaskException.java   # Custom exception
│                       └── DatabaseException.java
├── data/                                        # File storage directory (auto-created)
├── pom.xml                                      # Maven configuration
├── README.md                                    # This file
└── statement.md                                 # Project statement
```

## Installation & Setup

### Prerequisites
- Java JDK 11 or higher
- Maven 3.6 or higher
- Git (for version control)

### Steps to Install & Run

1. **Clone or download the project**
   ```bash
   git clone <repository-url>
   cd javapj
   ```

2. **Build the project using Maven**
   ```bash
   mvn clean compile
   ```

3. **Run the application**
   ```bash
   mvn exec:java
   ```
   
   Or compile and run manually:
   ```bash
   javac -cp "target/classes;lib/*" src/main/java/com/taskmanager/**/*.java
   java -cp "target/classes;lib/*" com.taskmanager.Main
   ```

4. **For Maven with dependencies**
   ```bash
   mvn clean package
   java -cp "target/task-management-system-1.0.0.jar:target/lib/*" com.taskmanager.Main
   ```

## Instructions for Testing

### Manual Testing

1. **Create a Task**
   - Select option 1 from the menu
   - Enter task details (title, description, priority, assigned to)
   - Verify task creation

2. **View All Tasks**
   - Select option 2
   - Verify all created tasks are displayed

3. **View Task by ID**
   - Select option 3
   - Enter a valid task ID
   - Verify task details are displayed

4. **Update Task**
   - Select option 4
   - Enter task ID and new details
   - Verify task is updated

5. **Delete Task**
   - Select option 5
   - Enter task ID
   - Verify task is deleted

6. **Filter Operations**
   - Test filtering by status (option 6)
   - Test filtering by priority (option 7)
   - Test high-priority pending tasks (option 8)

7. **Statistics**
   - Select option 9
   - Verify statistics are displayed correctly

8. **Concurrency Demo**
   - Select option 11
   - Observe multithreaded processing

### Test Scenarios

**Scenario 1: Complete Task Lifecycle**
1. Create a task with HIGH priority
2. View the task
3. Update the task status to IN_PROGRESS
4. Mark task as COMPLETED
5. View statistics to verify completion

**Scenario 2: File vs Database Storage**
- Toggle `useDatabase` flag in Main.java
- Test same operations with both storage types
- Verify data persistence

**Scenario 3: Exception Handling**
- Try to access non-existent task ID
- Try invalid enum values
- Verify proper error messages

## Key Java Concepts Demonstrated

### 1. OOP Concepts
- **Encapsulation**: Private fields with getters/setters in Task class
- **Constructor Overloading**: Multiple constructors in Task class
- **Method Overloading**: `update()` methods with different parameters
- **Method Overriding**: `toString()`, `equals()`, `hashCode()` in Task class
- **Polymorphism**: Interface-based DAO implementations
- **Inheritance**: Custom exceptions extending Exception class

### 2. Collections & Iterator
- **Map**: `ConcurrentHashMap` for caching in TaskService
- **List**: `ArrayList` for task collections
- **Iterator**: Used in FileTaskDAO for safe iteration and removal

### 3. Stream API
- Filtering, mapping, collecting operations
- Grouping and statistics
- Parallel stream operations

### 4. NIO2 & File I/O
- `Path` interface usage
- `Files` class operations
- Stream API with NIO2 (`Files.lines()`)
- File creation, reading, writing

### 5. JDBC
- Driver loading and connection management
- PreparedStatement for CRUD operations
- ResultSet handling
- Transaction management basics

### 6. Multithreading
- `ExecutorService` for thread pool management
- `Callable` and `Future` for concurrent task processing
- `ScheduledExecutorService` for periodic tasks
- Thread-safe collections

### 7. Exception Handling
- Custom exception classes
- Try-catch-finally blocks
- Exception propagation
- Error code management

## Screenshots

*Note: Add screenshots of the application running here*

## Future Enhancements

1. **User Authentication**: Add user login and session management
2. **Task Categories**: Support for task categorization
3. **Due Dates**: Add deadline tracking and reminders
4. **Task Dependencies**: Support for task relationships
5. **REST API**: Expose functionality via REST endpoints
6. **Web Interface**: Build a web-based UI
7. **Database Migration**: Support for PostgreSQL, MySQL
8. **Unit Tests**: Comprehensive JUnit test suite
9. **Logging**: Implement proper logging framework (Log4j/SLF4J)
10. **Configuration**: External configuration files

## Author

[Your Name]

## License

This project is created for educational purposes as part of the VITyarthi course evaluation.

#   j a v a p r o j e c t  
 #   j a v a p r o j e c t  
 #   j a v a p r o j e c t  
 #   j a v a p r o j e c t  
 