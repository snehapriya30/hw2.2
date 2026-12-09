package com.example.task2.dao;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.task2.entity.Employee;
import com.example.task2.repository.EmployeeRepository;

@Repository
public class EmployeeDAO {

    @Autowired
    private EmployeeRepository repo;

    public Employee saveEmployee(Employee employee) {
        return repo.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return repo.findById(id);
    }

    public void deleteEmployee(Long id) {
        repo.deleteById(id);
    }

    public boolean emailExists(String email) {
        return repo.existsByEmail(email);
    }

    public boolean emailExistsForAnotherEmployee(String email, Long id) {
        return repo.existsByEmailAndEmployeeIdNot(email, id);
    }

    public List<Employee> getByDepartment(String department) {
        return repo.findByDepartmentIgnoreCase(department);
    }

    public List<Employee> getBySalary(double salary) {
        return repo.findBySalaryGreaterThan(salary);
    }
}