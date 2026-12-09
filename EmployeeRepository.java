package com.example.task2.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.task2.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndEmployeeIdNot(String email, Long employeeId);

    List<Employee> findByDepartmentIgnoreCase(String department);

    List<Employee> findBySalaryGreaterThan(double salary);
}
