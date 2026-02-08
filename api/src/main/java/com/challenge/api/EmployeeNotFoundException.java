package com.challenge.api;

import java.util.UUID;

public class EmployeeNotFoundException extends RuntimeException {

    /**
     * Exception for when the employee with given UUID is not found
     * @param uuid Employee UUID
     */
    public EmployeeNotFoundException(UUID uuid) {
        super("Could not find employee " + uuid);
    }
}
