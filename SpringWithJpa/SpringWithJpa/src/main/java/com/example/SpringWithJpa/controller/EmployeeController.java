package com.example.SpringWithJpa.controller;

import com.example.SpringWithJpa.Repository.EmployeeRepository;
import com.example.SpringWithJpa.module.Employee;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeRepository repo;
    public EmployeeController(EmployeeRepository repo){
        this.repo = repo;
    }

    @PostMapping
    public Employee addEmployee(@RequestBody Employee emp){
        return repo.save(emp);
    }

    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable long id){
        return repo.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee emp){
        Employee existing = repo.findById(id).orElseThrow();
        existing.setName(emp.getName());
        existing.setSalary(emp.getSalary());
        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable long id){
        repo.deleteById(id);
        return "Empolyee deleted";
    }
}
