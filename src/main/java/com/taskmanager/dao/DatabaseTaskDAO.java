package com.taskmanager.dao;

import com.taskmanager.exception.TaskException;
import com.taskmanager.model.Task;
import com.taskmanager.model.TaskPriority;
import com.taskmanager.model.TaskStatus;
import com.taskmanager.util.DatabaseUtil;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Database-based Task DAO implementation using JDBC
 * Demonstrates:
 * - JDBC API usage
 * - JDBC Driver operations
 * - CRUD operations using JDBC
 * - PreparedStatement for security
 * - Exception handling
 */
public class DatabaseTaskDAO implements TaskDAO {
    private static final String CREATE_TABLE_SQL = 
        "CREATE TABLE IF NOT EXISTS tasks (" +
        "id INTEGER PRIMARY KEY AUTO_INCREMENT, " +
        "title VARCHAR(255) NOT NULL, " +
        "description TEXT, " +
        "priority VARCHAR(20) NOT NULL, " +
        "status VARCHAR(20) NOT NULL, " +
        "assigned_to VARCHAR(100), " +
        "created_at TIMESTAMP, " +
        "updated_at TIMESTAMP" +
        ")";

    private static final String INSERT_SQL = 
        "INSERT INTO tasks (title, description, priority, status, assigned_to, created_at, updated_at) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String SELECT_BY_ID_SQL = 
        "SELECT * FROM tasks WHERE id = ?";

    private static final String SELECT_ALL_SQL = 
        "SELECT * FROM tasks";

    private static final String UPDATE_SQL = 
        "UPDATE tasks SET title = ?, description = ?, priority = ?, status = ?, " +
        "assigned_to = ?, updated_at = ? WHERE id = ?";

    private static final String DELETE_SQL = 
        "DELETE FROM tasks WHERE id = ?";

    private static final String SELECT_BY_STATUS_SQL = 
        "SELECT * FROM tasks WHERE status = ?";

    private static final String SELECT_BY_PRIORITY_SQL = 
        "SELECT * FROM tasks WHERE priority = ?";

    public DatabaseTaskDAO() throws SQLException {
        initializeDatabase();
    }

    private void initializeDatabase() throws SQLException {
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(CREATE_TABLE_SQL);
        } catch (SQLException e) {
            throw new SQLException("Failed to initialize database: " + e.getMessage(), e);
        }
    }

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

    @Override
    public Optional<Task> read(int id) throws Exception {
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_BY_ID_SQL)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToTask(rs));
                }
            }
        } catch (SQLException e) {
            throw new TaskException("Database error while reading task: " + e.getMessage(), 
                                  "DB_READ_ERROR", e);
        }
        return Optional.empty();
    }

    @Override
    public void update(Task task) throws Exception {
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(UPDATE_SQL)) {
            
            pstmt.setString(1, task.getTitle());
            pstmt.setString(2, task.getDescription());
            pstmt.setString(3, task.getPriority().name());
            pstmt.setString(4, task.getStatus().name());
            pstmt.setString(5, task.getAssignedTo());
            pstmt.setTimestamp(6, Timestamp.valueOf(LocalDateTime.now()));
            pstmt.setInt(7, task.getId());
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new TaskException("Task with ID " + task.getId() + " not found", "TASK_NOT_FOUND");
            }
        } catch (SQLException e) {
            throw new TaskException("Database error while updating task: " + e.getMessage(), 
                                  "DB_UPDATE_ERROR", e);
        }
    }

    @Override
    public void delete(int id) throws Exception {
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DELETE_SQL)) {
            
            pstmt.setInt(1, id);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new TaskException("Task with ID " + id + " not found", "TASK_NOT_FOUND");
            }
        } catch (SQLException e) {
            throw new TaskException("Database error while deleting task: " + e.getMessage(), 
                                  "DB_DELETE_ERROR", e);
        }
    }

    @Override
    public List<Task> findAll() throws Exception {
        List<Task> tasks = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL_SQL)) {
            
            while (rs.next()) {
                tasks.add(mapResultSetToTask(rs));
            }
        } catch (SQLException e) {
            throw new TaskException("Database error while reading all tasks: " + e.getMessage(), 
                                  "DB_READ_ERROR", e);
        }
        return tasks;
    }

    @Override
    public List<Task> findByStatus(String status) throws Exception {
        List<Task> tasks = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_BY_STATUS_SQL)) {
            
            pstmt.setString(1, status);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    tasks.add(mapResultSetToTask(rs));
                }
            }
        } catch (SQLException e) {
            throw new TaskException("Database error while finding tasks by status: " + e.getMessage(), 
                                  "DB_READ_ERROR", e);
        }
        return tasks;
    }

    @Override
    public List<Task> findByPriority(String priority) throws Exception {
        List<Task> tasks = new ArrayList<>();
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_BY_PRIORITY_SQL)) {
            
            pstmt.setString(1, priority);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    tasks.add(mapResultSetToTask(rs));
                }
            }
        } catch (SQLException e) {
            throw new TaskException("Database error while finding tasks by priority: " + e.getMessage(), 
                                  "DB_READ_ERROR", e);
        }
        return tasks;
    }

    private Task mapResultSetToTask(ResultSet rs) throws SQLException {
        Task task = new Task();
        task.setId(rs.getInt("id"));
        task.setTitle(rs.getString("title"));
        task.setDescription(rs.getString("description"));
        task.setPriority(TaskPriority.valueOf(rs.getString("priority")));
        task.setStatus(TaskStatus.valueOf(rs.getString("status")));
        task.setAssignedTo(rs.getString("assigned_to"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            task.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            task.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return task;
    }
}

