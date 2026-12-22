package com.example.EmployeeManagementSystem_Lab6.Controller;

import com.example.EmployeeManagementSystem_Lab6.Api.ApiResponse;
import com.example.EmployeeManagementSystem_Lab6.Model.Employee;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/employee-manage")
public class EmployeeController {
    ArrayList<Employee> employees = new ArrayList<>();

    @GetMapping("/display")
    public ResponseEntity<?> getEmployees(){
        return ResponseEntity.status(200).body(employees);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEmployee(@RequestBody@Valid Employee employee, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        employees.add(employee);
        return ResponseEntity.status(200).body(new ApiResponse("The new employee has been added successfully."));
    }

    @PutMapping("/update/{ID}")
    public ResponseEntity<?> updateEmployee(@PathVariable String ID, @RequestBody@Valid Employee employee, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        for (int i=0; i < employees.size(); i++){
            if (employees.get(i).getID().equals(employee.getID())){
                employees.set(i, employee);
                return ResponseEntity.status(200).body(new ApiResponse("The employee data has been updated successfully."));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No employee with the ID '"+ID+"' was found."));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteEmployee(@PathVariable String ID){
        for (int i=0; i < employees.size(); i++){
            if (employees.get(i).getID().equals(ID)){
                employees.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("The employee data has been removed successfully."));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No employee with the ID '"+ID+"' was found."));
    }
}
