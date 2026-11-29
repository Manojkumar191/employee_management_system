package com.employee.ems.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Data Transfer Object (DTO) for receiving incoming Employee creation and update payloads.
 * 
 * Why DTOs are used instead of Entity directly:
 * 1. Security: Prevents "Over-Posting" / "Mass Assignment" attacks (e.g. client sending an ID or tampering with internal fields).
 * 2. Decoupling: Database schema changes do not immediately break external API contracts.
 * 3. Validation: Validation rules can be placed specifically on API inputs without polluting the database entity.
 * 
 * Validation Annotations Explained:
 * - @NotBlank: Ensures the string is not null and trimmed length is greater than 0.
 * - @Email: Validates that the string conforms to the standard RFC email format.
 * - @NotNull: Ensures that the field cannot be null (used for numeric types like Double).
 * - @Positive: Ensures the numeric value is strictly greater than zero (> 0).
 * - @Size: Constrains the character length between min and max bounds.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class EmployeeRequest {

    @NotBlank(message = "Employee name is mandatory and cannot be blank")
    @Size(min = 2, max = 100, message = "Employee name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Email address is mandatory")
    @Email(message = "Email must be a valid, well-formed email address (e.g., john.doe@example.com)")
    private String email;

    @NotBlank(message = "Department is mandatory and cannot be blank")
    private String department;

    @NotNull(message = "Salary is mandatory")
    @Positive(message = "Salary must be a positive number greater than zero")
    private Double salary;

}
