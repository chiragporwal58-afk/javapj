package com.taskmanager.dao;

import com.taskmanager.model.Task;
import java.util.List;
import java.util.Optional;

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

