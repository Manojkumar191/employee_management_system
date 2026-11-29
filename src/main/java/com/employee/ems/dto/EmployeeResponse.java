package com.employee.ems.dto;

import com.employee.ems.entity.Employee;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Data Transfer Object (DTO) for returning Employee data to client applications.
 * 
 * Benefits:
 * - Only exposes fields meant for public consumption.
 * - Shields internal database primary keys, audit timestamps, or sensitive information.
 * - Provides a clean static mapper method for converting Entity -> DTO.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class EmployeeResponse {

    private Long id;
    private String name;
    private String email;
    private String department;
    private Double salary;

    /**
     * Utility method to map an Employee entity into an EmployeeResponse DTO.
     * 
     * @param employee the source entity
     * @return the mapped response DTO
     */
    public static EmployeeResponse fromEntity(Employee employee) {
        if (employee == null) {
            return null;
        }
        return EmployeeResponse.builder()
                .id(employee.getId())
                .name(employee.getName())
                .email(employee.getEmail())
                .department(employee.getDepartment())
                .salary(employee.getSalary())
                .build();
    }

}
