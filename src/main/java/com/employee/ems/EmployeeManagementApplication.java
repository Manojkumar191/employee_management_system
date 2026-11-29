package com.employee.ems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Employee Management System (EMS) Application.
 * 
 * @SpringBootApplication is a convenience meta-annotation that bundles:
 * 1. @Configuration: Tags the class as a source of bean definitions for the application context.
 * 2. @EnableAutoConfiguration: Tells Spring Boot to automatically configure Spring based on the jar dependencies added.
 * 3. @ComponentScan: Directs Spring to look for components, configurations, and services in the 'com.employee.ems' package and its sub-packages.
 */
@SpringBootApplication
public class EmployeeManagementApplication {

    public static void main(String[] args) {
        // Bootstraps the application: initializes ApplicationContext, launches embedded Tomcat server on port 8080
        SpringApplication.run(EmployeeManagementApplication.class, args);
    }

}
