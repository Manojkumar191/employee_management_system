package com.employee.ems.service;

import com.employee.ems.dto.EmployeeRequest;
import com.employee.ems.dto.EmployeeResponse;
import com.employee.ems.entity.Employee;
import com.employee.ems.exception.EmailAlreadyExistsException;
import com.employee.ems.exception.EmployeeNotFoundException;
import com.employee.ems.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service implementation containing core business logic for Employee Management.
 * 
 * Concepts Explained:
 * - @Service: Specialization of @Component, indicating that this class contains business logic.
 *   Spring detects this class during component scanning and registers it as a Singleton bean in the IoC container.
 * 
 * - Dependency Injection (Constructor Injection):
 *   Notice we declare 'private final EmployeeRepository employeeRepository;' and use a constructor.
 *   Why Constructor Injection is superior to Field Injection (@Autowired on private field):
 *   1. Immutability: Dependencies can be declared 'final'.
 *   2. Safety: Prevents NullPointerExceptions because beans cannot be instantiated in an incomplete state.
 *   3. Testability: You can easily pass a mock repository in standard JUnit tests without needing Spring reflection.
 *   4. Circular Dependency Detection: Spring detects cyclic dependencies at startup rather than runtime.
 * 
 * - @Transactional: Manages database transaction boundaries automatically. If an unchecked exception occurs,
 *   the transaction rolls back; if execution completes normally, the transaction is committed.
 */
@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    /**
     * Constructor injection for EmployeeRepository.
     * 
     * In Spring 4.3+, when a class has a single constructor, @Autowired is implicit and optional.
     */
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        // Business Rule: Ensure email uniqueness before persisting
        if (employeeRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(request.getEmail());
        }

        // Map DTO -> Entity
        Employee employee = Employee.builder()
                .name(request.getName().trim())
                .email(request.getEmail().trim().toLowerCase())
                .department(request.getDepartment().trim())
                .salary(request.getSalary())
                .build();

        // Save entity via Repository
        Employee savedEmployee = employeeRepository.save(employee);

        // Map Entity -> DTO and return
        return EmployeeResponse.fromEntity(savedEmployee);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(EmployeeResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        return EmployeeResponse.fromEntity(employee);
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {
        // Fetch existing employee or throw 404
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        // Business Rule: If updating email, verify no OTHER employee is already using it
        String normalizedEmail = request.getEmail().trim().toLowerCase();
        if (employeeRepository.existsByEmailAndIdNot(normalizedEmail, id)) {
            throw new EmailAlreadyExistsException(normalizedEmail);
        }

        // Update properties
        existingEmployee.setName(request.getName().trim());
        existingEmployee.setEmail(normalizedEmail);
        existingEmployee.setDepartment(request.getDepartment().trim());
        existingEmployee.setSalary(request.getSalary());

        // Save updated entity
        Employee updatedEmployee = employeeRepository.save(existingEmployee);

        return EmployeeResponse.fromEntity(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        // Verify employee exists before attempting deletion
        if (!employeeRepository.existsById(id)) {
            throw new EmployeeNotFoundException(id);
        }

        employeeRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponse> searchByDepartment(String department) {
        return employeeRepository.findByDepartment(department.trim())
                .stream()
                .map(EmployeeResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponse> searchByName(String name) {
        return employeeRepository.findByNameContainingIgnoreCase(name.trim())
                .stream()
                .map(EmployeeResponse::fromEntity)
                .toList();
    }

}
