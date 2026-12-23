package com.example.EmployeeManagementSystem_Lab6.Homework_validationChecklist;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Company {
    @NotEmpty
    @Pattern(regexp = "^(7)([0-9])*$")
    @Size(min =10, max=10)
    private String CRNumber;
    @NotEmpty
    @Pattern(regexp = "^[0-9]*$")
    @Size(min =15, max=15)
    private String VATNumber;
    @NotEmpty
    private String name;
    @NotEmpty
    private String Sector;
    @NotEmpty
    private String numberOfEmployees;
    @NotEmpty
    @Pattern(regexp = "^Saudi Arabia$")
    private String country;
    @NotEmpty
    private String city;
    @NotEmpty
    private String district;
    private String streetName;
    @NotNull
    private User user;
}
