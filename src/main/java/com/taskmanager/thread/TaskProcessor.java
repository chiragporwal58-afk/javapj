package com.taskmanager.thread;

import com.taskmanager.model.Task;
import com.taskmanager.model.TaskStatus;
import com.taskmanager.service.TaskService;

import java.util.List;
import java.util.concurrent.Callable;

/**
 * Callable task processor for concurrent task processing
 * Demonstrates:
 * - Multithreading with Callable
 * - Thread execution
 * - Exception handling in threads
 */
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

