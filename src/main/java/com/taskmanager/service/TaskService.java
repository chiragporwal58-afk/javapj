package com.taskmanager.service;

import com.taskmanager.dao.TaskDAO;
import com.taskmanager.exception.TaskException;
import com.taskmanager.model.Task;
import com.taskmanager.model.TaskPriority;
import com.taskmanager.model.TaskStatus;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Service layer for Task management
 * Demonstrates:
 * - Collections (Map, List)
 * - Stream API operations
 * - Exception handling
 * - Business logic encapsulation
 */
public class TaskService {
    private TaskDAO taskDAO;
    // Using Map collection to cache tasks by status
    private Map<String, List<Task>> statusCache = new ConcurrentHashMap<>();
    
    public TaskService(TaskDAO taskDAO) {
        this.taskDAO = taskDAO;
    }

    public void createTask(String title, String description, TaskPriority priority, String assignedTo) 
            throws TaskException {
        try {
            Task task = new Task(title, description);
            task.setPriority(priority);
            task.setAssignedTo(assignedTo);
            taskDAO.create(task);
            invalidateCache();
        } catch (TaskException e) {
            throw e;
        } catch (Exception e) {
            throw new TaskException("Failed to create task: " + e.getMessage(), "CREATE_ERROR", e);
        }
    }

    public Task getTask(int id) throws TaskException {
        try {
            Optional<Task> task = taskDAO.read(id);
            if (task.isPresent()) {
                return task.get();
            }
            throw new TaskException("Task with ID " + id + " not found", "TASK_NOT_FOUND");
        } catch (TaskException e) {
            throw e;
        } catch (Exception e) {
            throw new TaskException("Failed to retrieve task: " + e.getMessage(), "READ_ERROR", e);
        }
    }

    public void updateTask(int id, String title, String description, TaskPriority priority) 
            throws TaskException {
        try {
            Task task = getTask(id);
            task.update(title, description, priority);
            taskDAO.update(task);
            invalidateCache();
        } catch (TaskException e) {
            throw e;
        } catch (Exception e) {
            throw new TaskException("Failed to update task: " + e.getMessage(), "UPDATE_ERROR", e);
        }
    }

    public void deleteTask(int id) throws TaskException {
        try {
            taskDAO.delete(id);
            invalidateCache();
        } catch (Exception e) {
            if (e instanceof TaskException) {
                throw (TaskException) e;
            }
            throw new TaskException("Failed to delete task: " + e.getMessage(), "DELETE_ERROR", e);
        }
    }

    public List<Task> getAllTasks() throws TaskException {
        try {
            return taskDAO.findAll();
        } catch (Exception e) {
            throw new TaskException("Failed to retrieve all tasks: " + e.getMessage(), "READ_ERROR", e);
        }
    }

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

    public List<Task> getTasksByPriority(TaskPriority priority) throws TaskException {
        try {
            return taskDAO.findByPriority(priority.name());
        } catch (Exception e) {
            throw new TaskException("Failed to retrieve tasks by priority: " + e.getMessage(), "READ_ERROR", e);
        }
    }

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

    public Map<TaskPriority, Long> getPriorityStatistics() throws TaskException {
        try {
            return getAllTasks().stream()
                    .collect(Collectors.groupingBy(
                            Task::getPriority,
                            Collectors.counting()
                    ));
        } catch (TaskException e) {
            throw e;
        }
    }

    public void markTaskAsCompleted(int id) throws TaskException {
        try {
            Task task = getTask(id);
            task.setStatus(TaskStatus.COMPLETED);
            taskDAO.update(task);
            invalidateCache();
        } catch (TaskException e) {
            throw e;
        } catch (Exception e) {
            throw new TaskException("Failed to mark task as completed: " + e.getMessage(), "UPDATE_ERROR", e);
        }
    }

    private void invalidateCache() {
        statusCache.clear();
    }
}

