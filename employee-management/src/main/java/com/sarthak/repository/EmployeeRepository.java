package com.sarthak.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sarthak.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}