package com.employee.ems.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Represents the Employee persistent entity mapped to the 'employees' MySQL table.
 * 
 * Concept Explanations:
 * - @Entity: Specifies that this Java class is an entity and mapped to a database table.
 * - @Table: Specifies the primary table for the annotated entity ('employees').
 * - @Id: Denotes the primary key of an entity.
 * - @GeneratedValue(strategy = GenerationType.IDENTITY): Indicates that the persistence provider
 *   must assign primary keys using a database identity column (MySQL AUTO_INCREMENT).
 * - @Column: Specifies the mapped column for a persistent property or field.
 * - Lombok: @Getter, @Setter, @NoArgsConstructor, @AllArgsConstructor, @Builder, @ToString
 *   generate getters, setters, constructors, builder pattern, and toString without boilerplate.
 */
@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "department", nullable = false)
    private String department;

    @Column(name = "salary", nullable = false)
    private Double salary;

}
