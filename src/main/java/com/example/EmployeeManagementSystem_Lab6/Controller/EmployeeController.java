package com.example.EmployeeManagementSystem_Lab6.Controller;

import com.example.EmployeeManagementSystem_Lab6.Api.ApiResponse;
import com.example.EmployeeManagementSystem_Lab6.Model.Employee;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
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

    @GetMapping("/search-by-position/{position}")
    public ResponseEntity<?> searchEmployeeByPosition(@PathVariable String position){
        position = position.toLowerCase();
        ArrayList<Employee> employeesByPosition = new ArrayList<>();
        if (position.matches("^((?i)supervisor(?-i))|((?i)coordinator(?-i))$")){
            for (Employee employee: employees){
                if (employee.getPosition().equals(position)){
                    employeesByPosition.add(employee);
                }
            }
            return ResponseEntity.status(200).body(employeesByPosition);
        }
        return ResponseEntity.status(400).body(new ApiResponse("The entered position value is invalid. Employee position can only be 'supervisor' or 'coordinator'."));
    }

    @GetMapping("/search-by-age-range/{min}/{max}")
    public ResponseEntity<?> searchEmployeeByAgeRange(@PathVariable int min, @PathVariable int max){
        ArrayList<Employee> employeesWithinAgeRange = new ArrayList<>();
        if (min < 26){
            return ResponseEntity.status(400).body(new ApiResponse("Invalid minimum age value. Employee's minimum age must be greater than 25 years."));
        }
        else if(max > 80){
            return ResponseEntity.status(400).body(new ApiResponse("Invalid maximum age value. Employee's maximum age must be less than 80 years."));
        }
        else if (min > max){
            return ResponseEntity.status(400).body(new ApiResponse("Invalid age range values. The minimum value of the range must be less than the maximum value."));
        }
        else {
            for (Employee employee: employees){
                if (employee.getAge() >= min && employee.getAge() <= max){
                    employeesWithinAgeRange.add(employee);
                }
            }
            if (employeesWithinAgeRange.isEmpty()){
                return ResponseEntity.status(200).body(new ApiResponse("There are no employees within the age range '"+min+"' and '"+max+"'"));
            }
            return ResponseEntity.status(200).body(employeesWithinAgeRange);
        }
    }

    @PutMapping("/annual-leave-apply/{ID}")
    public ResponseEntity<?> applyForAnnualLeave(@PathVariable String ID){
        for (Employee employee: employees){
            if (employee.getID().equals(ID)){
                if (employee.isOnLeave()){
                    return ResponseEntity.status(400).body(new ApiResponse("The employee with the ID '"+ID+"' is already on an annual leave."));
                }
                if (employee.getAnnualLeave() == 0){
                    return ResponseEntity.status(400).body(new ApiResponse("The employee with the ID '"+ID+"' has no remaining annual leave balance."));
                }
                employee.setOnLeave(true);
                employee.setAnnualLeave(employee.getAnnualLeave()-1);
                return ResponseEntity.status(200).body(new ApiResponse("The leave status of the employee with the ID '"+ID+"' has been set to 'true'."));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("No employee with the ID '"+ID+"' was found."));
    }

    @GetMapping("/no-annual-leave")
    public ResponseEntity<?> employeesWithNOAnnualLeave(){
        ArrayList<Employee> employeesWithNOAnnualLeave = new ArrayList<>();
        for (Employee employee: employees){
            if (employee.getAnnualLeave() == 0){
                employeesWithNOAnnualLeave.add(employee);
            }
        }
        if (employeesWithNOAnnualLeave.isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("There are no employees who have used up all of their annual leave."));
        }
        return ResponseEntity.status(200).body(employeesWithNOAnnualLeave);
    }

    @PutMapping("/change-position/{reqID}/{empID}")
    public ResponseEntity<?> changeEmployeePosition(@PathVariable String reqID, @PathVariable String empID){
        if (isNewID(reqID)){
            return ResponseEntity.status(400).body(new ApiResponse("The requester ID '"+reqID+"' can not be found, please check your entered ID."));
        }
        if (isNewID(empID)){
            return ResponseEntity.status(400).body(new ApiResponse("No employee with the ID '"+empID+"' was found."));
        }
        for (Employee employee: employees){
            if (employee.getID().equals(reqID)) {
                if (!employee.getPosition().equalsIgnoreCase("supervisor")) {
                    return ResponseEntity.status(400).body(new ApiResponse("Invalid request, the 'change employee position' request can only be processed by a supervisor."));
                }
            }
                if (employee.getID().equals(empID)){
                    if (employee.getAge() < 30 ){
                        return ResponseEntity.status(400).body(new ApiResponse("Invalid request, the employee age must be at least 30 years old."));
                    }
                    if (employee.isOnLeave()){
                        return ResponseEntity.status(400).body(new ApiResponse("Invalid request, the employee position cannot be changed while they are on annual leave."));
                    }
                    employee.setPosition("supervisor");
                }
            }

        return ResponseEntity.status(200).body(new ApiResponse("The employee position with the ID '"+empID+"' has been changed to 'Supervisor' successfully."));
    }
}
