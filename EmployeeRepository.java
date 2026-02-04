package com.example.employeeadress.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employeeadress.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
