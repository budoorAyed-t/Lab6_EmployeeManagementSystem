package com.example.EmployeeManagementSystem_Lab6.Homework_validationChecklist;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor
public class Protection {
    @NotEmpty
    @Pattern(regexp = "^((?i)Gold(?-i))|((?i)Platinum(?-i))$")
    private String type;
    private final String title = "Jarir Protection";
    @NotEmpty
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[/. ])$")
    private String description;
    @NotNull
    @Positive
    private double price;
    private Warranty warranty;
    @NotNull
    private Specification specification;
    private ArrayList<Review> reviews;
}
