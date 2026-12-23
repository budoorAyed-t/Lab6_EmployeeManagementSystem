package com.example.EmployeeManagementSystem_Lab6.Homework_validationChecklist;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {
    @NotEmpty
    @Pattern(regexp = "^(5)([0-9])*$")
    @Size(min = 9, max =9)
    private String phoneNumber;
    @NotEmpty
    private String firstName;
    @NotEmpty
    private String lastName;
    @NotEmpty
    @Email
    private String emailAddress;
    @NotEmpty
    @Size(min = 8)
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])$")
    private String password;
}

