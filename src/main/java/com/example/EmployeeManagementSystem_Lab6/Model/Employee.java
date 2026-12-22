package com.example.EmployeeManagementSystem_Lab6.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Employee {
    @NotEmpty(message = "Employee ID must nut be empty.")
    @Size(min = 3, message = "Employee ID must be at least 3 digits.")
    private final String ID;
    @NotEmpty(message = "Employee name must not be empty.")
    @Size(min = 5, message ="Employee name must contain at least 5 letters.")
    @Pattern(regexp = "^[a-zA-z]+[a-zA-z ]$")
    private String name;
    @Email
    private String email;
    @Size(min = 10, max = 10, message = "Phone number consists only of 10 digits.")
    @Pattern(regexp = "^05[0-9]*$", message = "Phone number must start with '05'")
    private String phoneNumber;
    @NotNull(message = "Employee age must not be empty.")
    @Min(value = 26, message = "Employee age must be greater than 25.")
    private int age;
    @NotEmpty(message = "Employee position must not be empty.")
    @Pattern(regexp = "^supervisor|coordinator$",
            message = "Employee position can be either 'supervisor' or 'coordinator'")
    private String position;
    @AssertFalse(message = "Employee on leave status must be initially set to 'false'.")
    private boolean onLeave = false;
    @NotEmpty(message = "Employee hire date can not be empty.")
    @PastOrPresent(message = "Employee hire date must be in the present or the past.")
    private LocalDate hireDate;
    @NotNull(message = "Employee annual leave must not be empty.")
    @Positive(message = "Employee annual leave must be a positive number.")
    private int annualLeave;
}
