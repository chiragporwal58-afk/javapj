# VS Code Quick Start Guide

## All Project Files Overview

### Java Source Files (14 files)
1. `src/main/java/com/taskmanager/Main.java` - Main application
2. `src/main/java/com/taskmanager/model/Task.java` - Task entity
3. `src/main/java/com/taskmanager/model/TaskPriority.java` - Priority enum
4. `src/main/java/com/taskmanager/model/TaskStatus.java` - Status enum
5. `src/main/java/com/taskmanager/dao/TaskDAO.java` - DAO interface
6. `src/main/java/com/taskmanager/dao/FileTaskDAO.java` - File storage
7. `src/main/java/com/taskmanager/dao/DatabaseTaskDAO.java` - Database storage
8. `src/main/java/com/taskmanager/service/TaskService.java` - Business logic
9. `src/main/java/com/taskmanager/util/DatabaseUtil.java` - JDBC utility
10. `src/main/java/com/taskmanager/util/FileUtil.java` - File utility
11. `src/main/java/com/taskmanager/thread/TaskProcessor.java` - Thread processor
12. `src/main/java/com/taskmanager/thread/TaskScheduler.java` - Thread scheduler
13. `src/main/java/com/taskmanager/exception/TaskException.java` - Custom exception
14. `src/main/java/com/taskmanager/exception/DatabaseException.java` - DB exception

### Configuration & Documentation Files
- `pom.xml` - Maven configuration
- `README.md` - Project documentation
- `statement.md` - Project statement
- `CODE_STRUCTURE.md` - Code structure guide
- `.gitignore` - Git ignore rules

## VS Code Tips to View All Files

### Method 1: Use Explorer Sidebar
1. Press `Ctrl+Shift+E` (or `Cmd+Shift+E` on Mac) to open Explorer
2. Click on folders to expand and see all files
3. Click any file to open it

### Method 2: Quick Open All Files
1. Press `Ctrl+P` (or `Cmd+P` on Mac) to open Quick Open
2. Type file name to search and open
3. Use `Ctrl+Tab` to cycle through open files

### Method 3: Open Multiple Files in Split View
1. Right-click on a file in Explorer → "Open to the Side"
2. Or use `Ctrl+\` to split editor
3. Open multiple files side by side

### Method 4: Use Search to Find All Files
1. Press `Ctrl+Shift+F` (or `Cmd+Shift+F` on Mac)
2. Search for any term to see all occurrences
3. Click on results to jump to files

### Method 5: Command Palette - Open All Java Files
1. Press `Ctrl+Shift+P` (or `Cmd+Shift+P` on Mac)
2. Type "File: Open File" and select
3. Navigate to files

## VS Code Keyboard Shortcuts

| Action | Windows/Linux | Mac |
|--------|--------------|-----|
| Open Explorer | `Ctrl+Shift+E` | `Cmd+Shift+E` |
| Quick Open File | `Ctrl+P` | `Cmd+P` |
| Search in Files | `Ctrl+Shift+F` | `Cmd+Shift+F` |
| Split Editor | `Ctrl+\` | `Cmd+\` |
| Command Palette | `Ctrl+Shift+P` | `Cmd+Shift+P` |
| Switch Tabs | `Ctrl+Tab` | `Cmd+Tab` |
| Close Tab | `Ctrl+W` | `Cmd+W` |
| Open Terminal | `Ctrl+`` | `Cmd+`` |

## Recommended VS Code Extensions

Install these extensions for better Java development:

1. **Extension Pack for Java** (by Microsoft)
   - Includes Java Language Support, Debugger, Maven, etc.

2. **Maven for Java** (by Microsoft)

3. **Project Manager** (by Alessandro Fragnani)
   - Helps manage multiple projects

## Quick Commands to Run Project

### In VS Code Terminal (`Ctrl+``):

```bash
# Build project
mvn clean compile

# Run project
mvn exec:java

# Or if Maven not configured, compile manually:
javac -cp "target/classes" src/main/java/com/taskmanager/**/*.java
java -cp "src/main/java" com.taskmanager.Main
```

## File Navigation Tips

1. **Go to Definition**: `F12` or `Ctrl+Click` on any class/method
2. **Find All References**: `Shift+F12`
3. **Go to Symbol**: `Ctrl+Shift+O` (in file) or `Ctrl+T` (in workspace)
4. **Outline View**: `Ctrl+Shift+O` shows all symbols in current file

## View All Files at Once - Quick Script

You can create a simple batch script to open all files. Create `open-all-files.bat`:

```batch
@echo off
code src\main\java\com\taskmanager\Main.java
code src\main\java\com\taskmanager\model\Task.java
code src\main\java\com\taskmanager\model\TaskPriority.java
code src\main\java\com\taskmanager\model\TaskStatus.java
code src\main\java\com\taskmanager\dao\TaskDAO.java
code src\main\java\com\taskmanager\dao\FileTaskDAO.java
code src\main\java\com\taskmanager\dao\DatabaseTaskDAO.java
code src\main\java\com\taskmanager\service\TaskService.java
code src\main\java\com\taskmanager\util\DatabaseUtil.java
code src\main\java\com\taskmanager\util\FileUtil.java
code src\main\java\com\taskmanager\thread\TaskProcessor.java
code src\main\java\com\taskmanager\thread\TaskScheduler.java
code src\main\java\com\taskmanager\exception\TaskException.java
code src\main\java\com\taskmanager\exception\DatabaseException.java
code pom.xml
code README.md
code statement.md
```

Run it from terminal: `.\open-all-files.bat`

