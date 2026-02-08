package com.challenge.api;

public class InvalidEmployeeException extends RuntimeException {
    /**
     * Exception to be used when a create employee request is malformed or invalid
     * @param reason Reason for the employee not being created
     */
    public InvalidEmployeeException(String reason) {
        super("Failed to create new Employee: " + reason);
    }
}
