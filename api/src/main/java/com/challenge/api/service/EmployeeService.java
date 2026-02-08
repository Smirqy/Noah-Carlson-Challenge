package com.challenge.api.service;

import com.challenge.api.InvalidEmployeeException;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeModel;
import java.time.Instant;
import java.util.*;
import org.springframework.stereotype.Service;

/**
 * Creates and stores employees
 */
@Service
public class EmployeeService {
    private static final Map<UUID, Employee> employees = new HashMap<>();

    /**
     * Validates and adds a new EmployeeModel to the EmployeeService Storage
     * @param employee employee to be added
     * @return Employee object that was added to the EmployeeService Storage
     */
    public Employee createEmployee(EmployeeModel employee) {
        if (employee.getEmail() != null
                && !employee.getEmail().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new InvalidEmployeeException("Email is missing or malformed");
        }

        if (employee.getAge() != null && (employee.getAge() < 1 || employee.getAge() > 150)) {
            throw new InvalidEmployeeException("Age is missing or malformed");
        }

        if (employee.getSalary() != null && employee.getSalary() < 0) {
            throw new InvalidEmployeeException("Salary is missing or malformed");
        }

        Instant contractTerminationDate = employee.getContractTerminationDate();
        if (contractTerminationDate != null && contractTerminationDate.isBefore(employee.getContractHireDate())) {
            throw new InvalidEmployeeException("ContractTerminationDate is malformed");
        }

        if (employee.getFullName() == null) {
            employee.setFullName(employee.getFirstName() + " " + employee.getLastName());
        }

        UUID uuid = UUID.randomUUID();
        employee.setUuid(uuid);

        employees.put(uuid, employee);
        return employee;
    }

    /**
     * Returns employee with given UUID null otherwise
     * @param id Employee UUID
     * @return Employee or null
     */
    public Employee getEmployee(UUID id) {
        return employees.get(id);
    }

    /**
     * Returns all the employees in the EmployeeService storage
     * @return list of all employees
     */
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees.values());
    }
}
