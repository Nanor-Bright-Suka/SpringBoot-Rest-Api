package com.nanor.rest_api.Service;

import com.nanor.rest_api.Entity.Employee;

import java.util.List;

public interface EmployeeService {

    public Employee createEmployeeService(Employee employee);

  public List<Employee> getAllEmployeeService();

  public Employee updateEmployeeService(long id, Employee employee);

   public void deleteEmployeeService(long id);

}
