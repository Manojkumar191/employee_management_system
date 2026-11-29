package com.employee.ems.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom unchecked exception thrown when an employee cannot be found by ID or criteria.
 * 
 * Concept Explanations:
 * - RuntimeException: Unchecked exception in Java, allowing clean service layer code without
 *   mandatory 'throws' clauses everywhere.
 * - @ResponseStatus(HttpStatus.NOT_FOUND): Signals Spring that if this exception escapes
 *   unhandled, it should default to HTTP 404 Not Found.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class EmployeeNotFoundException extends RuntimeException {

    public EmployeeNotFoundException(String message) {
        super(message);
    }

    public EmployeeNotFoundException(Long id) {
        super(String.format("Employee not found with id: %d", id));
    }

}
