package com.nanor.rest_api.Controller;


import com.nanor.rest_api.Entity.Employee;
import com.nanor.rest_api.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;
    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
    return ResponseEntity
            .ok()
            .body(employeeService.createEmployeeService(employee));
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getallEmployees(){
        return ResponseEntity
                .ok()
                .body(employeeService.getAllEmployeeService());
    }

    @PatchMapping("/{employeeId}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable(name = "employeeId") long id, @RequestBody Employee employee){
        return ResponseEntity
                .ok()
                .body(employeeService.updateEmployeeService(id, employee));
    }

    @DeleteMapping("/{employeeId}")
    public void deleteEmployee(@PathVariable(name = "employeeId") long id){
        employeeService.deleteEmployeeService(id);

    }



}
