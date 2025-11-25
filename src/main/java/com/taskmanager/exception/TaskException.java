package com.taskmanager.exception;

/**
 * Custom exception class for Task-related errors
 * Demonstrates exception handling and inheritance
 */
public class TaskException extends Exception {
    private String errorCode;

    // Constructor overloading
    public TaskException(String message) {
        super(message);
    }

    public TaskException(String message, Throwable cause) {
        super(message, cause);
    }

    public TaskException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public TaskException(String message, String errorCode, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}

