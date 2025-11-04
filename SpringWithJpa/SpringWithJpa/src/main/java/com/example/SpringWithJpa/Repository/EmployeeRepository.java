package com.example.SpringWithJpa.Repository;
import com.example.SpringWithJpa.module.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository< Employee, Long> {

}
