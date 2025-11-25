package com.taskmanager.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Task model class demonstrating OOP concepts
 * - Encapsulation with private fields and getters/setters
 * - Constructor overloading
 * - equals() and hashCode() overriding
 */
public class Task {
    private int id;
    private String title;
    private String description;
    private TaskPriority priority;
    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String assignedTo;

    // Default constructor
    public Task() {
        this.createdAt = LocalDateTime.now();
        this.status = TaskStatus.PENDING;
        this.priority = TaskPriority.MEDIUM;
    }

    // Constructor overloading - with title only
    public Task(String title) {
        this();
        this.title = title;
    }

    // Constructor overloading - with title and description
    public Task(String title, String description) {
        this(title);
        this.description = description;
    }

    // Constructor overloading - full constructor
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

    // Copy constructor
    public Task(Task other) {
        this.id = other.id;
        this.title = other.title;
        this.description = other.description;
        this.priority = other.priority;
        this.status = other.status;
        this.assignedTo = other.assignedTo;
        this.createdAt = other.createdAt;
        this.updatedAt = other.updatedAt;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        this.updatedAt = LocalDateTime.now();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
        this.updatedAt = LocalDateTime.now();
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
        this.updatedAt = LocalDateTime.now();
    }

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
}

