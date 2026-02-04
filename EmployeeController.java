package com.example.employeeadress.controller;
import org.springframework.web.bind.annotation.*;

import com.example.employeeadress.entity.Employee;
import com.example.employeeadress.service.EmployeeService;


@RestController
@RequestMapping("/employees")
public class EmployeeController {
	

	    private final EmployeeService employeeService;

	    public EmployeeController(EmployeeService employeeService) {
	        this.employeeService = employeeService;
	    }

	    @PostMapping
	    public Employee save(@RequestBody Employee employee) {
	        return employeeService.saveEmployee(employee);
	    }

	    @GetMapping("/{id}")
	    public Employee get(@PathVariable Long id) {
	        return employeeService.getEmployee(id);
	    }


}
