package com.nanor.rest_api.Service;

import com.nanor.rest_api.Entity.Employee;
import com.nanor.rest_api.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class EmployeeImple implements EmployeeService{

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeImple(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    
    @Override
    public Employee createEmployeeService(Employee employee){
        Employee newEmployee = employeeRepository.save(employee);
        System.out.println("New Employee Created Successfully");
        return newEmployee;
    }

    @Override
    public List<Employee> getAllEmployeeService(){
       List<Employee> allEmployees =  employeeRepository.findAll();
        long count = employeeRepository.count();
        System.out.printf("All %d employee%s fetched successfully.%n", count, count == 1 ? "" : "s");
        return allEmployees;
    }


    @Override
    public Employee updateEmployeeService(long id, Employee employee) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        existingEmployee.setFirstname(employee.getFirstname());
        existingEmployee.setRole(employee.getRole());
        existingEmployee.setAge(employee.getAge());
        System.out.println("Employee with id " + id + " updated successfully.");
        return employeeRepository.save(existingEmployee);
    }


    @Override
    public void deleteEmployeeService(long id){
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
       employeeRepository.delete(existingEmployee);
       System.out.println("Employee with id " + id + " deleted successfully.");
    }


}
