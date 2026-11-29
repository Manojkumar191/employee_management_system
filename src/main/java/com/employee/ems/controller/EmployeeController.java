package com.employee.ems.controller;

import com.employee.ems.dto.EmployeeRequest;
import com.employee.ems.dto.EmployeeResponse;
import com.employee.ems.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller exposing Employee Management HTTP Endpoints.
 * 
 * Concepts & Annotations Explained:
 * - @RestController: Marks this class as a RESTful web controller. Combines @Controller and @ResponseBody,
 *   meaning return values of methods are automatically serialized into JSON and written directly to the HTTP response body.
 * 
 * - @RequestMapping("/api/employees"): Sets the base URI path for all endpoints in this controller.
 * 
 * - @PostMapping: Handles HTTP POST requests (used for resource creation).
 * - @GetMapping: Handles HTTP GET requests (used for resource retrieval).
 * - @PutMapping: Handles HTTP PUT requests (used for idempotent resource updates/replacements).
 * - @DeleteMapping: Handles HTTP DELETE requests (used for resource removal).
 * 
 * - @Valid: Triggers Jakarta Bean Validation on the incoming payload (validating @NotBlank, @Email, @Positive, etc.).
 *   If validation fails, Spring throws MethodArgumentNotValidException before the method body runs.
 * 
 * - @RequestBody: Deserializes the incoming JSON HTTP request body into the Java EmployeeRequest object via Jackson.
 * - @PathVariable: Extracts dynamic values from URI path segments (e.g. {id} or {department}).
 * - @RequestParam: Extracts query string parameters (e.g. /search?name=John).
 */
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    /**
     * Constructor injection for EmployeeService.
     */
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     * API 1: Create a new Employee
     * POST /api/employees
     * 
     * @param request validated employee creation payload
     * @return created employee with HTTP status 201 (Created)
     */
    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest request) {
        EmployeeResponse response = employeeService.createEmployee(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * API 2: Get All Employees
     * GET /api/employees
     * 
     * @return list of all employees with HTTP status 200 (OK)
     */
    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees() {
        List<EmployeeResponse> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    /**
     * API 3: Get Employee by ID
     * GET /api/employees/{id}
     * 
     * @param id employee ID from path
     * @return employee details with HTTP status 200 (OK)
     */
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable Long id) {
        EmployeeResponse response = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(response);
    }

    /**
     * API 4: Update Employee
     * PUT /api/employees/{id}
     * 
     * @param id employee ID from path
     * @param request validated employee update payload
     * @return updated employee details with HTTP status 200 (OK)
     */
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequest request) {
        EmployeeResponse response = employeeService.updateEmployee(id, request);
        return ResponseEntity.ok(response);
    }

    /**
     * API 5: Delete Employee
     * DELETE /api/employees/{id}
     * 
     * @param id employee ID from path
     * @return confirmation message with HTTP status 200 (OK)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", String.format("Employee with ID %d has been deleted successfully", id));
        response.put("status", "SUCCESS");
        return ResponseEntity.ok(response);
    }

    /**
     * API 6: Search Employees by Department
     * GET /api/employees/department/{department}
     * 
     * @param department department name from path
     * @return list of matching employees with HTTP status 200 (OK)
     */
    @GetMapping("/department/{department}")
    public ResponseEntity<List<EmployeeResponse>> searchByDepartment(@PathVariable String department) {
        List<EmployeeResponse> employees = employeeService.searchByDepartment(department);
        return ResponseEntity.ok(employees);
    }

    /**
     * API 7: Search Employees by Name (Partial & Case-Insensitive)
     * GET /api/employees/search?name={name}
     * 
     * @param name query parameter for employee name
     * @return list of matching employees with HTTP status 200 (OK)
     */
    @GetMapping("/search")
    public ResponseEntity<List<EmployeeResponse>> searchByName(@RequestParam(name = "name") String name) {
        List<EmployeeResponse> employees = employeeService.searchByName(name);
        return ResponseEntity.ok(employees);
    }

}
