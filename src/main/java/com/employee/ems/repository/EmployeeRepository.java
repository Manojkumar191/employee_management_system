package com.employee.ems.repository;

import com.employee.ems.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA Repository interface for the Employee entity.
 * 
 * Concepts Explained:
 * - @Repository: Indicates that this interface is a "Repository" / Data Access Object (DAO) component
 *   in Spring's IoC container. It also enables automatic translation of SQL/JDBC exceptions into
 *   Spring's DataAccessException hierarchy. (Note: Optional on interfaces extending JpaRepository,
 *   but explicitly added here as best practice for layered architecture clarity).
 * 
 * - JpaRepository<Employee, Long>: Provides out-of-the-box methods:
 *   save(), findById(), findAll(), deleteById(), count(), existsById(), etc.
 * 
 * - Query Method Derivation:
 *   Spring Data JPA parses method names based on conventions:
 *   - 'findByDepartment(String department)' -> Generates:
 *     SELECT * FROM employees WHERE department = ?
 *   - 'findByNameContainingIgnoreCase(String name)' -> Generates:
 *     SELECT * FROM employees WHERE UPPER(name) LIKE UPPER(CONCAT('%', ?, '%'))
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /**
     * Find all employees belonging to a specific department (case-sensitive exact match).
     * 
     * @param department the department name
     * @return list of matching employees
     */
    List<Employee> findByDepartment(String department);

    /**
     * Search employees whose name contains the search keyword, ignoring case.
     * Equivalent to SQL: WHERE LOWER(name) LIKE LOWER('%keyword%')
     * 
     * @param name the keyword to search
     * @return list of matching employees
     */
    List<Employee> findByNameContainingIgnoreCase(String name);

    /**
     * Find an employee by exact email address.
     * 
     * @param email the employee email
     * @return optional containing the employee if found
     */
    Optional<Employee> findByEmail(String email);

    /**
     * Check if an employee exists with the given email.
     * 
     * @param email the employee email
     * @return true if email exists, false otherwise
     */
    boolean existsByEmail(String email);

    /**
     * Check if an employee exists with the given email, excluding a specific employee ID.
     * Useful for validation during updates.
     * 
     * @param email the employee email
     * @param id the employee ID to exclude
     * @return true if another employee already uses this email
     */
    boolean existsByEmailAndIdNot(String email, Long id);

}
