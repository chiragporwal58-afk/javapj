package com.taskmanager.thread;

import com.taskmanager.model.Task;
import com.taskmanager.model.TaskStatus;
import com.taskmanager.service.TaskService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * Task Scheduler for concurrent operations
 * Demonstrates:
 * - Multithreading
 * - ExecutorService
 * - Future and Callable
 * - Thread synchronization
 * - Concurrent collections
 */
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

    public void schedulePeriodicTaskStatusUpdate() {
        scheduledExecutorService.scheduleAtFixedRate(() -> {
            try {
                System.out.println("Periodic update running on thread: " + 
                                 Thread.currentThread().getName());
                // Perform periodic updates here
            } catch (Exception e) {
                System.err.println("Error in periodic update: " + e.getMessage());
            }
        }, 0, 5, TimeUnit.SECONDS);
    }

    public void shutdown() {
        executorService.shutdown();
        scheduledExecutorService.shutdown();
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
            if (!scheduledExecutorService.awaitTermination(60, TimeUnit.SECONDS)) {
                scheduledExecutorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            scheduledExecutorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}

