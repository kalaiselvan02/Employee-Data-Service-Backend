package com.example.SpringWithJpa.service;

import com.example.SpringWithJpa.Repository.EmployeeRepository;
import com.example.SpringWithJpa.exception.ResourceNotFoundException;
import com.example.SpringWithJpa.module.Employee;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;


public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found with ID: " + id));
    }

    public Employee createEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee employeeDetails){
        Employee employee = employeeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found with ID: " + id));

        employee.setName(employeeDetails.getName());
        employee.setSalary(employee.getSalary());

        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long id){
        Employee employee = employeeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found with ID: "+id));
        employeeRepository.delete(employee);
    }
}
