package com.example.EmployeeManagementSystem_Lab6.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Employee {
    @NotEmpty(message = "Employee ID must nut be empty.")
    @Size(min = 3, message = "Employee ID must be at least 3 digits.")
    @Pattern(regexp = "^([1-9])+([0-9])*", message = "Employee ID can only contain digits.")
    private final String ID;
    @NotEmpty(message = "Employee name must not be empty.")
    @Size(min = 5, message ="Employee name must contain at least 5 letters.")
    @Pattern(regexp = "^([a-zA-z])+([a-zA-z ])*$", message = "Employee name can only contain letters.")
    private String name;
    @Email
    private String email;
    @Size(min = 10, max = 10, message = "Phone number must consist of 10 digits.")
    @Pattern(regexp = "^(05)([0-9])*$", message = "Phone number must start with '05', and only contain digits.")
    private String phoneNumber;
    @NotNull(message = "Employee age must not be empty.")
    @Min(value = 26, message = "Employee age must be greater than 25 years.")
    @Max(value = 79, message = "Employee age must be less than 80 years.")
    private int age;
    @NotEmpty(message = "Employee position must not be empty.")
    @Pattern(regexp = "^((?i)supervisor(?-i))|((?i)coordinator(?-i))$",
            message = "Employee position can only be 'supervisor' or 'coordinator'")
    private String position;
    //@AssertFalse(message = "Employee on leave status must initially be set to 'false'.")
    private boolean onLeave;
    @NotNull(message = "Employee hire date can not be empty.")
    @PastOrPresent(message = "Employee hire date must be in the present or the past.")
    @DateTimeFormat(pattern = "yyyy-mm-dd")
    private LocalDate hireDate;
    @NotNull(message = "Employee annual leave must not be empty.")
    @Positive(message = "Employee annual leave must be a positive number.")
    private int annualLeave;
}
