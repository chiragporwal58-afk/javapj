package com.taskmanager;

import com.taskmanager.dao.DatabaseTaskDAO;
import com.taskmanager.dao.FileTaskDAO;
import com.taskmanager.dao.TaskDAO;
import com.taskmanager.exception.TaskException;
import com.taskmanager.model.Task;
import com.taskmanager.model.TaskPriority;
import com.taskmanager.model.TaskStatus;
import com.taskmanager.service.TaskService;
import com.taskmanager.thread.TaskScheduler;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Main application class
 * Demonstrates:
 * - Complete application flow
 * - Exception handling with try-catch
 * - User interaction
 * - Integration of all components
 */
public class Main {
    private static TaskService taskService;
    private static TaskScheduler taskScheduler;
    private static Scanner scanner = new Scanner(System.in);
    private static boolean useDatabase = true; // Toggle between file and database

    public static void main(String[] args) {
        System.out.println("=== Task Management System ===");
        System.out.println("Demonstrating: OOP, Collections, Stream API, NIO2, JDBC, Multithreading\n");

        try {
            initializeSystem();
            runApplication();
        } catch (Exception e) {
            System.err.println("Fatal error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cleanup();
        }
    }

    private static void initializeSystem() {
        try {
            TaskDAO taskDAO;
            
            if (useDatabase) {
                System.out.println("Initializing Database DAO...");
                taskDAO = new DatabaseTaskDAO();
            } else {
                System.out.println("Initializing File DAO...");
                taskDAO = new FileTaskDAO();
            }
            
            taskService = new TaskService(taskDAO);
            taskScheduler = new TaskScheduler(taskService);
            
            System.out.println("System initialized successfully!\n");
        } catch (Exception e) {
            System.err.println("Failed to initialize system: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private static void runApplication() {
        boolean running = true;
        
        while (running) {
            try {
                displayMenu();
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        createTask();
                        break;
                    case 2:
                        viewAllTasks();
                        break;
                    case 3:
                        viewTaskById();
                        break;
                    case 4:
                        updateTask();
                        break;
                    case 5:
                        deleteTask();
                        break;
                    case 6:
                        viewTasksByStatus();
                        break;
                    case 7:
                        viewTasksByPriority();
                        break;
                    case 8:
                        viewHighPriorityPendingTasks();
                        break;
                    case 9:
                        viewStatistics();
                        break;
                    case 10:
                        markTaskAsCompleted();
                        break;
                    case 11:
                        demonstrateConcurrency();
                        break;
                    case 12:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (TaskException e) {
                System.err.println("Error: " + e.getMessage());
                if (e.getErrorCode() != null) {
                    System.err.println("Error Code: " + e.getErrorCode());
                }
            } catch (Exception e) {
                System.err.println("Unexpected error: " + e.getMessage());
                e.printStackTrace();
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Create Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. View Task by ID");
        System.out.println("4. Update Task");
        System.out.println("5. Delete Task");
        System.out.println("6. View Tasks by Status");
        System.out.println("7. View Tasks by Priority");
        System.out.println("8. View High Priority Pending Tasks");
        System.out.println("9. View Statistics");
        System.out.println("10. Mark Task as Completed");
        System.out.println("11. Demonstrate Concurrency");
        System.out.println("12. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void createTask() throws TaskException {
        System.out.println("\n=== Create Task ===");
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        
        System.out.print("Enter priority (LOW, MEDIUM, HIGH, URGENT): ");
        TaskPriority priority = TaskPriority.valueOf(scanner.nextLine().toUpperCase());
        
        System.out.print("Enter assigned to (optional): ");
        String assignedTo = scanner.nextLine();
        
        taskService.createTask(title, description, priority, assignedTo);
        System.out.println("Task created successfully!");
    }

    private static void viewAllTasks() throws TaskException {
        System.out.println("\n=== All Tasks ===");
        List<Task> tasks = taskService.getAllTasks();
        
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
        } else {
            tasks.forEach(System.out::println);
        }
    }

    private static void viewTaskById() throws TaskException {
        System.out.println("\n=== View Task by ID ===");
        System.out.print("Enter task ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        
        Task task = taskService.getTask(id);
        System.out.println(task);
    }

    private static void updateTask() throws TaskException {
        System.out.println("\n=== Update Task ===");
        System.out.print("Enter task ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Enter new title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter new description: ");
        String description = scanner.nextLine();
        
        System.out.print("Enter new priority (LOW, MEDIUM, HIGH, URGENT): ");
        TaskPriority priority = TaskPriority.valueOf(scanner.nextLine().toUpperCase());
        
        taskService.updateTask(id, title, description, priority);
        System.out.println("Task updated successfully!");
    }

    private static void deleteTask() throws TaskException {
        System.out.println("\n=== Delete Task ===");
        System.out.print("Enter task ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        
        taskService.deleteTask(id);
        System.out.println("Task deleted successfully!");
    }

    private static void viewTasksByStatus() throws TaskException {
        System.out.println("\n=== View Tasks by Status ===");
        System.out.print("Enter status (PENDING, IN_PROGRESS, COMPLETED, CANCELLED): ");
        TaskStatus status = TaskStatus.valueOf(scanner.nextLine().toUpperCase());
        
        List<Task> tasks = taskService.getTasksByStatus(status);
        
        if (tasks.isEmpty()) {
            System.out.println("No tasks found with status: " + status);
        } else {
            tasks.forEach(System.out::println);
        }
    }

    private static void viewTasksByPriority() throws TaskException {
        System.out.println("\n=== View Tasks by Priority ===");
        System.out.print("Enter priority (LOW, MEDIUM, HIGH, URGENT): ");
        TaskPriority priority = TaskPriority.valueOf(scanner.nextLine().toUpperCase());
        
        List<Task> tasks = taskService.getTasksByPriority(priority);
        
        if (tasks.isEmpty()) {
            System.out.println("No tasks found with priority: " + priority);
        } else {
            tasks.forEach(System.out::println);
        }
    }

    private static void viewHighPriorityPendingTasks() throws TaskException {
        System.out.println("\n=== High Priority Pending Tasks ===");
        List<Task> tasks = taskService.getHighPriorityPendingTasks();
        
        if (tasks.isEmpty()) {
            System.out.println("No high priority pending tasks found.");
        } else {
            tasks.forEach(System.out::println);
        }
    }

    private static void viewStatistics() throws TaskException {
        System.out.println("\n=== Task Statistics ===");
        
        Map<TaskStatus, Long> statusStats = taskService.getTaskStatistics();
        System.out.println("\nTasks by Status:");
        statusStats.forEach((status, count) -> 
            System.out.println("  " + status + ": " + count));
        
        Map<TaskPriority, Long> priorityStats = taskService.getPriorityStatistics();
        System.out.println("\nTasks by Priority:");
        priorityStats.forEach((priority, count) -> 
            System.out.println("  " + priority + ": " + count));
    }

    private static void markTaskAsCompleted() throws TaskException {
        System.out.println("\n=== Mark Task as Completed ===");
        System.out.print("Enter task ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        
        taskService.markTaskAsCompleted(id);
        System.out.println("Task marked as completed!");
    }

    private static void demonstrateConcurrency() {
        System.out.println("\n=== Demonstrating Concurrency ===");
        try {
            List<Task> tasks = taskScheduler.processTasksConcurrently();
            System.out.println("Processed " + tasks.size() + " tasks concurrently");
            
            // Start periodic scheduler
            taskScheduler.schedulePeriodicTaskStatusUpdate();
            System.out.println("Periodic scheduler started. It will run for 10 seconds...");
            Thread.sleep(10000);
            
        } catch (Exception e) {
            System.err.println("Error in concurrency demonstration: " + e.getMessage());
        }
    }

    private static void cleanup() {
        if (taskScheduler != null) {
            taskScheduler.shutdown();
        }
        if (scanner != null) {
            scanner.close();
        }
        System.out.println("\nApplication closed. Goodbye!");
    }
}

