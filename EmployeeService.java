package com.example.employeeadress.service;
import org.springframework.stereotype.Service;

import com.example.employeeadress.entity.Employee;
import com.example.employeeadress.repository.EmployeeRepository;


@Service
public class EmployeeService {
	
	    private final EmployeeRepository employeeRepository;

	    public EmployeeService(EmployeeRepository employeeRepository) {
	        this.employeeRepository = employeeRepository;
	    }

	    public Employee saveEmployee(Employee employee) {

	        // Synchronize both sides
	        employee.getAddress().setEmployee(employee);

	        return employeeRepository.save(employee);
	    }

	    public Employee getEmployee(Long id) {
	        return employeeRepository.findById(id).orElseThrow();
	    }

}
