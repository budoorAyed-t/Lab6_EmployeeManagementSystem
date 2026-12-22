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
        if (isNewID(employee.getID())) {
            if (employee.isOnLeave()) {
                employee.setOnLeave(false);
                employee.setPosition(employee.getPosition().toLowerCase());
                employees.add(employee);
                return ResponseEntity.status(200).body(new ApiResponse("The initial value of 'on leave' must be 'false'. " +
                        "The new employee has been added, with the 'on leave' value set to 'false'."));
            }
            employee.setPosition(employee.getPosition().toLowerCase());
            employees.add(employee);
            return ResponseEntity.status(200).body(new ApiResponse("The new employee has been added successfully."));
        }
        else {
            return ResponseEntity.status(400).body(new ApiResponse("There is already an employee with the ID '"+employee.getID()+"'. " +
                    "Adding new employee process failed."));
        }
    }

    private boolean isNewID(String ID){
        for (Employee employee: employees){
            if (employee.getID().equals(ID)){
                return false;
            }
        }
        return true;
    }

    @PutMapping("/update/{ID}")
    public ResponseEntity<?> updateEmployee(@PathVariable String ID, @RequestBody@Valid Employee employee, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if (!employee.getID().equals(ID)){
            return ResponseEntity.status(400).body(new ApiResponse("Mismatch found between ID entered and employee ID in the new data. Employee ID cannot be modified."));
        }
        for (int i=0; i < employees.size(); i++){
            if (employees.get(i).getID().equals(employee.getID())){
                employees.set(i, employee);
                return ResponseEntity.status(200).body(new ApiResponse("The employee data has been updated successfully."));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No employee with the ID '"+ID+"' was found."));
    }

    @DeleteMapping("/delete/{ID}")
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
