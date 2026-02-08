package com.challenge.api.controller;

import com.challenge.api.EmployeeNotFoundException;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeModel;
import com.challenge.api.service.EmployeeService;
import java.util.List;
import java.util.UUID;
import org.springframework.web.bind.annotation.*;

/**
 * Fill in the missing aspects of this Spring Web REST Controller. Don't forget to add a Service layer.
 */
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private final EmployeeService employeesService;

    EmployeeController(EmployeeService employeesService) {
        this.employeesService = employeesService;
    }

    /**
     * Endpoint for returning all the stored employees
     * @return One or more Employees.
     */
    @GetMapping("/all")
    public List<Employee> getAllEmployees() {
        return employeesService.getAllEmployees();
    }

    /**
     * Endpoint for getting employee with UUID
     * @param uuid Employee UUID
     * @return Requested Employee if exists else 404 error
     */
    @GetMapping("/{uuid}")
    public Employee getEmployeeByUuid(@PathVariable UUID uuid) {
        Employee employee = employeesService.getEmployee(uuid);
        if (employee == null) {
            throw new EmployeeNotFoundException(uuid);
        }
        return employee;
    }

    /**
     * Endpoint for creating a new employee
     * @param requestBody employee to be created
     * @return Newly created Employee else 400 error
     */
    @PostMapping()
    public Employee createEmployee(@RequestBody EmployeeModel requestBody) {
        return employeesService.createEmployee(requestBody);
    }
}
