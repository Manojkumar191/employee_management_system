package com.employee.ems.service;

import com.employee.ems.dto.EmployeeRequest;
import com.employee.ems.dto.EmployeeResponse;

import java.util.List;

/**
 * Service interface defining the business operations contract for Employee Management.
 * 
 * Why use an Interface?
 * 1. Loose Coupling: Hides concrete implementation details from the controller layer.
 * 2. Testability: Enables effortless mocking with frameworks like Mockito in unit tests.
 * 3. Flexibility: Multiple implementations can be switched or decorated (e.g. caching, auditing)
 *    without modifying the controller code.
 */
public interface EmployeeService {

    /**
     * Creates and persists a new employee.
     * 
     * @param request the employee creation payload
     * @return the created employee response with assigned ID
     */
    EmployeeResponse createEmployee(EmployeeRequest request);

    /**
     * Retrieves all employees from the database.
     * 
     * @return list of all employee responses
     */
    List<EmployeeResponse> getAllEmployees();

    /**
     * Retrieves a single employee by their unique primary key ID.
     * 
     * @param id the employee ID
     * @return the matching employee response
     */
    EmployeeResponse getEmployeeById(Long id);

    /**
     * Updates an existing employee's details.
     * 
     * @param id the employee ID to update
     * @param request the new employee data
     * @return the updated employee response
     */
    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);

    /**
     * Deletes an employee by their ID.
     * 
     * @param id the employee ID to delete
     */
    void deleteEmployee(Long id);

    /**
     * Searches for employees belonging to a specific department.
     * 
     * @param department the department name
     * @return list of matching employees
     */
    List<EmployeeResponse> searchByDepartment(String department);

    /**
     * Searches for employees whose name contains the search term (case-insensitive).
     * 
     * @param name the name or partial name to match
     * @return list of matching employees
     */
    List<EmployeeResponse> searchByName(String name);

}
