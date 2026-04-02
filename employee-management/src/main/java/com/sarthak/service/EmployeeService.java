package com.sarthak.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.sarthak.entity.Employee;
import com.sarthak.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    // 🔹 Save Employee
    public Employee saveEmployee(Employee emp) {
        return repo.save(emp);
    }

    // 🔹 Get All Employees
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    // 🔥 IMPORTANT: Get Employee By ID
    public Employee getEmployeeById(Long id) {
        return repo.findById(id).orElse(null);
    }
}