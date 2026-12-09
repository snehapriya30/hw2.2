package com.example.task2.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.task2.dao.EmployeeDAO;
import com.example.task2.entity.Employee;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeDAO dao;
    public Employee addEmployee(Employee employee) {

        if (dao.emailExists(employee.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        employee.setEmployeeId(null);

        return dao.saveEmployee(employee);
    }
    public List<Employee> getAllEmployees() {
        return dao.getAllEmployees();
    }
    public Employee getEmployeeById(Long id) {

        return dao.getEmployeeById(id)
                .orElseThrow(() ->
                    new RuntimeException("Employee not found with ID: " + id));
    }
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existing = getEmployeeById(id);

        if (dao.emailExistsForAnotherEmployee(employee.getEmail(), id)) {
            throw new RuntimeException("Email already exists");
        }

        existing.setEmployeeName(employee.getEmployeeName());
        existing.setEmail(employee.getEmail());
        existing.setDepartment(employee.getDepartment());
        existing.setDesignation(employee.getDesignation());
        existing.setSalary(employee.getSalary());
        existing.setJoiningDate(employee.getJoiningDate());

        return dao.saveEmployee(existing);
    }
    public String deleteEmployee(Long id) {

        getEmployeeById(id);

        dao.deleteEmployee(id);

        return "Employee deleted successfully";
    }
    public List<Employee> getByDepartment(String department) {
        return dao.getByDepartment(department);
    }
    public List<Employee> getEmployeesAbove50000() {
        return dao.getBySalary(50000);
    }

    public Employee updateSalary(Long id, double salary) {

        Employee employee = getEmployeeById(id);

        employee.setSalary(salary);

        return dao.saveEmployee(employee);
    }
}