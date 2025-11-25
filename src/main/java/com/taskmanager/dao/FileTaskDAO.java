package com.taskmanager.dao;

import com.taskmanager.exception.TaskException;
import com.taskmanager.model.Task;
import com.taskmanager.model.TaskPriority;
import com.taskmanager.model.TaskStatus;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * File-based Task DAO implementation
 * Demonstrates:
 * - File I/O with NIO2
 * - Path interface
 * - Stream API with NIO2
 * - Exception handling with try-catch
 * - Iterator usage
 */
public class FileTaskDAO implements TaskDAO {
    private static final String DATA_DIR = "data";
    private static final String TASKS_FILE = "tasks.txt";
    private Path tasksPath;
    private DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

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

    @Override
    public Optional<Task> read(int id) throws Exception {
        try {
            // Use Stream API with NIO2 to read and filter
            return Files.lines(tasksPath)
                    .filter(line -> !line.trim().isEmpty())
                    .map(this::parseTaskFromLine)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .filter(task -> task.getId() == id)
                    .findFirst();
        } catch (IOException e) {
            throw new TaskException("Failed to read task: " + e.getMessage(), "FILE_READ_ERROR", e);
        }
    }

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

    @Override
    public void delete(int id) throws Exception {
        try {
            // Read all tasks, remove the matching one, write back
            List<Task> tasks = findAll();
            
            // Using Iterator to safely remove
            Iterator<Task> iterator = tasks.iterator();
            boolean removed = false;
            while (iterator.hasNext()) {
                if (iterator.next().getId() == id) {
                    iterator.remove();
                    removed = true;
                    break;
                }
            }
            
            if (!removed) {
                throw new TaskException("Task with ID " + id + " not found", "TASK_NOT_FOUND");
            }
            
            writeAllTasks(tasks);
        } catch (IOException e) {
            throw new TaskException("Failed to delete task: " + e.getMessage(), "FILE_DELETE_ERROR", e);
        }
    }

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

    @Override
    public List<Task> findByStatus(String status) throws Exception {
        try {
            // Use Stream API to filter by status
            return Files.lines(tasksPath)
                    .filter(line -> !line.trim().isEmpty())
                    .map(this::parseTaskFromLine)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .filter(task -> task.getStatus().name().equalsIgnoreCase(status))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new TaskException("Failed to find tasks by status: " + e.getMessage(), "FILE_READ_ERROR", e);
        }
    }

    @Override
    public List<Task> findByPriority(String priority) throws Exception {
        try {
            // Use Stream API to filter by priority
            return Files.lines(tasksPath)
                    .filter(line -> !line.trim().isEmpty())
                    .map(this::parseTaskFromLine)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .filter(task -> task.getPriority().name().equalsIgnoreCase(priority))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new TaskException("Failed to find tasks by priority: " + e.getMessage(), "FILE_READ_ERROR", e);
        }
    }

    private int generateNextId() throws Exception {
        List<Task> tasks = findAll();
        return tasks.stream()
                .mapToInt(Task::getId)
                .max()
                .orElse(0) + 1;
    }

    private String formatTaskForFile(Task task) {
        return String.format("%d|%s|%s|%s|%s|%s|%s|%s",
                task.getId(),
                escape(task.getTitle()),
                escape(task.getDescription()),
                task.getPriority().name(),
                task.getStatus().name(),
                task.getAssignedTo() != null ? escape(task.getAssignedTo()) : "",
                task.getCreatedAt() != null ? task.getCreatedAt().format(formatter) : "",
                task.getUpdatedAt() != null ? task.getUpdatedAt().format(formatter) : "");
    }

    private Optional<Task> parseTaskFromLine(String line) {
        try {
            String[] parts = line.split("\\|");
            if (parts.length < 8) {
                return Optional.empty();
            }
            
            Task task = new Task();
            task.setId(Integer.parseInt(parts[0]));
            task.setTitle(unescape(parts[1]));
            task.setDescription(unescape(parts[2]));
            task.setPriority(TaskPriority.valueOf(parts[3]));
            task.setStatus(TaskStatus.valueOf(parts[4]));
            task.setAssignedTo(parts[5].isEmpty() ? null : unescape(parts[5]));
            task.setCreatedAt(parts[6].isEmpty() ? null : LocalDateTime.parse(parts[6], formatter));
            task.setUpdatedAt(parts[7].isEmpty() ? null : LocalDateTime.parse(parts[7], formatter));
            
            return Optional.of(task);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    private void writeAllTasks(List<Task> tasks) throws IOException {
        // Use Stream API to format and write all tasks
        String content = tasks.stream()
                .map(this::formatTaskForFile)
                .collect(Collectors.joining(System.lineSeparator()));
        
        if (!content.isEmpty()) {
            content += System.lineSeparator();
        }
        
        Files.write(tasksPath, content.getBytes(), StandardOpenOption.TRUNCATE_EXISTING);
    }

    private String escape(String str) {
        if (str == null) return "";
        return str.replace("|", "\\|").replace("\n", "\\n");
    }

    private String unescape(String str) {
        if (str == null) return "";
        return str.replace("\\|", "|").replace("\\n", "\n");
    }
}

