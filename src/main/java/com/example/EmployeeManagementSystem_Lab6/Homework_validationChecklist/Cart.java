package com.example.EmployeeManagementSystem_Lab6.Homework_validationChecklist;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Cart {
    @NotNull
    private Product product;
    @NotNull
    @Positive
    private int quantity = 1;
    private Protection protection;
    @Positive
    private int protectionQuantity;
    @Positive
    private double total;
    private VATSummary vatSummary;
}
