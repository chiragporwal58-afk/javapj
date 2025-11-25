# Code Structure & Key Snippets

## Project Overview

This document provides an overview of the code structure and demonstrates key Java concepts implemented in the Task Management System.

## Complete File Structure

```
javapj/
├── src/main/java/com/taskmanager/
│   ├── Main.java                          # Application entry point
│   ├── model/
│   │   ├── Task.java                      # Task entity (OOP concepts)
│   │   ├── TaskPriority.java             # Priority enum
│   │   └── TaskStatus.java               # Status enum
│   ├── dao/
│   │   ├── TaskDAO.java                   # DAO interface
│   │   ├── FileTaskDAO.java              # File I/O with NIO2
│   │   └── DatabaseTaskDAO.java          # JDBC implementation
│   ├── service/
│   │   └── TaskService.java              # Business logic + Collections
│   ├── util/
│   │   ├── DatabaseUtil.java             # JDBC utility
│   │   └── FileUtil.java                 # NIO2 utility
│   ├── thread/
│   │   ├── TaskProcessor.java            # Callable for multithreading
│   │   └── TaskScheduler.java            # ExecutorService usage
│   └── exception/
│       ├── TaskException.java            # Custom exception
│       └── DatabaseException.java        # Database exception
├── pom.xml                                # Maven configuration
├── README.md                              # Project documentation
├── statement.md                          # Project statement
└── .gitignore                            # Git ignore file
```

## Key Code Snippets by Concept

### 1. OOP - Constructor Overloading (Task.java)

```java
// Default constructor
public Task() {
    this.createdAt = LocalDateTime.now();
    this.status = TaskStatus.PENDING;
    this.priority = TaskPriority.MEDIUM;
}

// Constructor with title
public Task(String title) {
    this();
    this.title = title;
}

// Constructor with title and description
public Task(String title, String description) {
    this(title);
    this.description = description;
}

// Full constructor
public Task(int id, String title, String description, TaskPriority priority, 
            TaskStatus status, String assignedTo) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.priority = priority;
    this.status = status;
    this.assignedTo = assignedTo;
    this.createdAt = LocalDateTime.now();
    this.updatedAt = LocalDateTime.now();
}
```

### 2. OOP - Method Overloading (Task.java)

```java
// Method overloading - update with title
public void update(String title) {
    this.title = title;
    this.updatedAt = LocalDateTime.now();
}

// Method overloading - update with title and description
public void update(String title, String description) {
    this.title = title;
    this.description = description;
    this.updatedAt = LocalDateTime.now();
}

// Method overloading - update with all fields
public void update(String title, String description, TaskPriority priority) {
    this.title = title;
    this.description = description;
    this.priority = priority;
    this.updatedAt = LocalDateTime.now();
}
```

### 3. OOP - Method Overriding (Task.java)

```java
// Overriding toString()
@Override
public String toString() {
    return String.format("Task{id=%d, title='%s', description='%s', priority=%s, status=%s, assignedTo='%s', createdAt=%s}",
            id, title, description, priority, status, assignedTo, createdAt);
}

// Overriding equals() - demonstrating polymorphism
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Task task = (Task) obj;
    return id == task.id && Objects.equals(title, task.title);
}

// Overriding hashCode()
@Override
public int hashCode() {
    return Objects.hash(id, title);
}
```

### 4. Exception Handling - Try-Catch (FileTaskDAO.java)

```java
@Override
public void create(Task task) throws Exception {
    try {
        // Generate ID if not set
        if (task.getId() == 0) {
            task.setId(generateNextId());
        }
        
        // Append task to file using NIO2
        String taskLine = formatTaskForFile(task) + System.lineSeparator();
        Files.write(tasksPath, taskLine.getBytes(), StandardOpenOption.APPEND);
    } catch (IOException e) {
        throw new TaskException("Failed to create task: " + e.getMessage(), "FILE_CREATE_ERROR", e);
    }
}
```

### 5. NIO2 - Path Interface & File Operations (FileTaskDAO.java)

```java
public FileTaskDAO() throws IOException {
    // Create data directory if it doesn't exist using NIO2
    Path dataDir = Paths.get(DATA_DIR);
    if (!Files.exists(dataDir)) {
        Files.createDirectories(dataDir);
    }
    this.tasksPath = dataDir.resolve(TASKS_FILE);
    
    // Create file if it doesn't exist
    if (!Files.exists(tasksPath)) {
        Files.createFile(tasksPath);
    }
}
```

### 6. Stream API with NIO2 (FileTaskDAO.java)

```java
@Override
public List<Task> findAll() throws Exception {
    try {
        // Use Stream API to read and parse all tasks
        return Files.lines(tasksPath)
                .filter(line -> !line.trim().isEmpty())
                .map(this::parseTaskFromLine)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());
    } catch (IOException e) {
        throw new TaskException("Failed to read all tasks: " + e.getMessage(), "FILE_READ_ERROR", e);
    }
}
```

### 7. Iterator Usage (FileTaskDAO.java)

```java
@Override
public void update(Task task) throws Exception {
    try {
        // Read all tasks, update the matching one, write back
        List<Task> tasks = findAll();
        boolean found = false;
        
        // Using Iterator to traverse and update
        Iterator<Task> iterator = tasks.iterator();
        while (iterator.hasNext()) {
            Task t = iterator.next();
            if (t.getId() == task.getId()) {
                int index = tasks.indexOf(t);
                tasks.set(index, task);
                found = true;
                break;
            }
        }
        
        if (!found) {
            throw new TaskException("Task with ID " + task.getId() + " not found", "TASK_NOT_FOUND");
        }
        
        // Write all tasks back to file
        writeAllTasks(tasks);
    } catch (IOException e) {
        throw new TaskException("Failed to update task: " + e.getMessage(), "FILE_UPDATE_ERROR", e);
    }
}
```

### 8. JDBC - CRUD Operations (DatabaseTaskDAO.java)

```java
@Override
public void create(Task task) throws Exception {
    try (Connection conn = DatabaseUtil.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {
        
        pstmt.setString(1, task.getTitle());
        pstmt.setString(2, task.getDescription());
        pstmt.setString(3, task.getPriority().name());
        pstmt.setString(4, task.getStatus().name());
        pstmt.setString(5, task.getAssignedTo());
        pstmt.setTimestamp(6, Timestamp.valueOf(
            task.getCreatedAt() != null ? task.getCreatedAt() : LocalDateTime.now()));
        pstmt.setTimestamp(7, Timestamp.valueOf(
            task.getUpdatedAt() != null ? task.getUpdatedAt() : LocalDateTime.now()));
        
        int rowsAffected = pstmt.executeUpdate();
        if (rowsAffected == 0) {
            throw new TaskException("Failed to create task", "DB_CREATE_ERROR");
        }
        
        // Get generated ID
        try (ResultSet rs = pstmt.getGeneratedKeys()) {
            if (rs.next()) {
                task.setId(rs.getInt(1));
            }
        }
    } catch (SQLException e) {
        throw new TaskException("Database error while creating task: " + e.getMessage(), 
                              "DB_CREATE_ERROR", e);
    }
}
```

### 9. JDBC Driver Loading (DatabaseUtil.java)

```java
static {
    try {
        // Load JDBC Driver
        Class.forName("org.h2.Driver");
    } catch (ClassNotFoundException e) {
        throw new RuntimeException("H2 Driver not found", e);
    }
}

public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
}
```

### 10. Collections - Map Usage (TaskService.java)

```java
// Using Map collection to cache tasks by status
private Map<String, List<Task>> statusCache = new ConcurrentHashMap<>();

public List<Task> getTasksByStatus(TaskStatus status) throws TaskException {
    String statusKey = status.name();
    
    // Check cache first
    if (statusCache.containsKey(statusKey)) {
        return new ArrayList<>(statusCache.get(statusKey));
    }
    
    try {
        List<Task> tasks = taskDAO.findByStatus(statusKey);
        statusCache.put(statusKey, new ArrayList<>(tasks));
        return tasks;
    } catch (Exception e) {
        throw new TaskException("Failed to retrieve tasks by status: " + e.getMessage(), "READ_ERROR", e);
    }
}
```

### 11. Stream API Operations (TaskService.java)

```java
// Using Stream API for complex queries
public List<Task> getHighPriorityPendingTasks() throws TaskException {
    try {
        return getAllTasks().stream()
                .filter(task -> task.getPriority() == TaskPriority.HIGH || 
                               task.getPriority() == TaskPriority.URGENT)
                .filter(task -> task.getStatus() == TaskStatus.PENDING)
                .sorted(Comparator.comparing(Task::getPriority, 
                        Comparator.comparing(TaskPriority::getLevel).reversed()))
                .collect(Collectors.toList());
    } catch (TaskException e) {
        throw e;
    }
}

// Using Stream API for statistics
public Map<TaskStatus, Long> getTaskStatistics() throws TaskException {
    try {
        return getAllTasks().stream()
                .collect(Collectors.groupingBy(
                        Task::getStatus,
                        Collectors.counting()
                ));
    } catch (TaskException e) {
        throw e;
    }
}
```

### 12. Multithreading - Callable (TaskProcessor.java)

```java
public class TaskProcessor implements Callable<List<Task>> {
    private TaskService taskService;
    private TaskStatus statusFilter;

    public TaskProcessor(TaskService taskService, TaskStatus statusFilter) {
        this.taskService = taskService;
        this.statusFilter = statusFilter;
    }

    @Override
    public List<Task> call() throws Exception {
        try {
            System.out.println("Thread " + Thread.currentThread().getName() + 
                             " processing tasks with status: " + statusFilter);
            
            // Simulate some processing time
            Thread.sleep(100);
            
            return taskService.getTasksByStatus(statusFilter);
        } catch (Exception e) {
            System.err.println("Error in TaskProcessor: " + e.getMessage());
            throw e;
        }
    }
}
```

### 13. Multithreading - ExecutorService (TaskScheduler.java)

```java
public class TaskScheduler {
    private TaskService taskService;
    private ExecutorService executorService;
    private ScheduledExecutorService scheduledExecutorService;

    public TaskScheduler(TaskService taskService) {
        this.taskService = taskService;
        this.executorService = Executors.newFixedThreadPool(5);
        this.scheduledExecutorService = Executors.newScheduledThreadPool(2);
    }

    public List<Task> processTasksConcurrently() throws InterruptedException, ExecutionException {
        List<Callable<List<Task>>> tasks = new ArrayList<>();
        
        // Create tasks for different statuses
        for (TaskStatus status : TaskStatus.values()) {
            tasks.add(new TaskProcessor(taskService, status));
        }
        
        // Execute all tasks concurrently
        List<Future<List<Task>>> futures = executorService.invokeAll(tasks);
        
        List<Task> allTasks = new ArrayList<>();
        for (Future<List<Task>> future : futures) {
            try {
                allTasks.addAll(future.get());
            } catch (ExecutionException e) {
                System.err.println("Error processing task: " + e.getMessage());
            }
        }
        
        return allTasks;
    }
}
```

### 14. Interface & Polymorphism (TaskDAO.java)

```java
/**
 * Data Access Object interface
 * Demonstrates interface usage and abstraction
 */
public interface TaskDAO {
    // CRUD operations
    void create(Task task) throws Exception;
    Optional<Task> read(int id) throws Exception;
    void update(Task task) throws Exception;
    void delete(int id) throws Exception;
    List<Task> findAll() throws Exception;
    List<Task> findByStatus(String status) throws Exception;
    List<Task> findByPriority(String priority) throws Exception;
}
```

### 15. Custom Exception (TaskException.java)

```java
/**
 * Custom exception class for Task-related errors
 * Demonstrates exception handling and inheritance
 */
public class TaskException extends Exception {
    private String errorCode;

    // Constructor overloading
    public TaskException(String message) {
        super(message);
    }

    public TaskException(String message, Throwable cause) {
        super(message, cause);
    }

    public TaskException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public TaskException(String message, String errorCode, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
```

## Running the Application

### Compile and Run with Maven:
```bash
mvn clean compile
mvn exec:java
```

### Or compile manually:
```bash
javac -cp "target/classes;lib/*" src/main/java/com/taskmanager/**/*.java
java -cp "target/classes;lib/*" com.taskmanager.Main
```

## Summary of Java Concepts Demonstrated

✅ **OOP Concepts**
- Encapsulation (private fields, getters/setters)
- Constructor overloading (4 different constructors)
- Method overloading (update methods)
- Method overriding (toString, equals, hashCode)
- Polymorphism (interface-based DAO)
- Inheritance (custom exceptions)

✅ **Collections & Iterator**
- Map (ConcurrentHashMap for caching)
- List (ArrayList for task collections)
- Iterator (safe iteration and removal)

✅ **Stream API**
- Filtering, mapping, collecting
- Grouping operations
- Statistics generation

✅ **NIO2 & File I/O**
- Path interface
- Files class operations
- Stream API with NIO2

✅ **JDBC**
- Driver loading
- Connection management
- PreparedStatement
- CRUD operations
- ResultSet handling

✅ **Multithreading**
- ExecutorService
- Callable and Future
- ScheduledExecutorService
- Thread-safe collections

✅ **Exception Handling**
- Custom exceptions
- Try-catch-finally
- Exception propagation
- Error codes

