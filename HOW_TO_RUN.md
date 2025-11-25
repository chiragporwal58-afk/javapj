# How to Run the Task Management System

## Prerequisites

- **Java JDK 11 or higher** installed
- **H2 Database JAR file** (for database functionality)

## Method 1: Using Maven (If Installed)

If you have Maven installed:

```bash
# Compile the project
mvn clean compile

# Run the application
mvn exec:java
```

## Method 2: Manual Compilation & Run (No Maven Required)

### Step 1: Download H2 Database JAR

1. Download H2 Database from: https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar
2. Save it in a `lib` folder in your project root:
   ```
   javapj/
   └── lib/
       └── h2-2.2.224.jar
   ```

### Step 2: Compile the Project

**Option A: Using the provided script (Windows)**
```powershell
.\compile.bat
```

**Option B: Manual compilation**
```bash
# Create lib directory and download H2 JAR first, then:
javac -cp "lib/h2-2.2.224.jar" -d target/classes src/main/java/com/taskmanager/**/*.java
```

**Option C: Compile each package separately**
```bash
javac -cp "lib/h2-2.2.224.jar" -d target/classes src/main/java/com/taskmanager/model/*.java
javac -cp "lib/h2-2.2.224.jar;target/classes" -d target/classes src/main/java/com/taskmanager/exception/*.java
javac -cp "lib/h2-2.2.224.jar;target/classes" -d target/classes src/main/java/com/taskmanager/util/*.java
javac -cp "lib/h2-2.2.224.jar;target/classes" -d target/classes src/main/java/com/taskmanager/dao/*.java
javac -cp "lib/h2-2.2.224.jar;target/classes" -d target/classes src/main/java/com/taskmanager/service/*.java
javac -cp "lib/h2-2.2.224.jar;target/classes" -d target/classes src/main/java/com/taskmanager/thread/*.java
javac -cp "lib/h2-2.2.224.jar;target/classes" -d target/classes src/main/java/com/taskmanager/Main.java
```

### Step 3: Run the Application

**Option A: Using the provided script (Windows)**
```powershell
.\run.bat
```

**Option B: Manual run**
```bash
java -cp "target/classes;lib/h2-2.2.224.jar" com.taskmanager.Main
```

**For Linux/Mac (use : instead of ;)**
```bash
java -cp "target/classes:lib/h2-2.2.224.jar" com.taskmanager.Main
```

## Method 3: Using VS Code

1. Open the project in VS Code
2. Install "Extension Pack for Java" if not already installed
3. Press `F5` or go to Run → Start Debugging
4. Select "Java" as the environment
5. The application will run!

## Quick Start Scripts

I've created helper scripts for you:
- `compile.bat` - Compiles the project
- `run.bat` - Runs the application
- `compile-and-run.bat` - Does both

Just double-click or run them in PowerShell!

## Troubleshooting

### Error: "package com.taskmanager does not exist"
- Make sure you're compiling from the project root
- Check that all source files are in the correct package structure

### Error: "ClassNotFoundException: org.h2.Driver"
- Download H2 JAR file and place it in `lib/` folder
- Make sure the JAR is in the classpath when running

### Error: "java: command not found"
- Make sure Java JDK is installed
- Check with: `java -version`
- Add Java to your PATH environment variable

### Error: "UnsupportedClassVersionError"
- You need Java 11 or higher
- Check your Java version: `java -version`
- Update to Java 11+ if needed

## Application Usage

Once running, you'll see a menu:

```
=== Task Management System ===
=== Main Menu ===
1. Create Task
2. View All Tasks
3. View Task by ID
4. Update Task
5. Delete Task
6. View Tasks by Status
7. View Tasks by Priority
8. View High Priority Pending Tasks
9. View Statistics
10. Mark Task as Completed
11. Demonstrate Concurrency
12. Exit
```

Follow the prompts to use the application!

## Notes

- The application uses **H2 in-memory database** by default
- Data is stored in memory and will be lost when the application closes
- To use file storage, modify `useDatabase = false` in `Main.java`
- File storage creates a `data/` folder with `tasks.txt`

