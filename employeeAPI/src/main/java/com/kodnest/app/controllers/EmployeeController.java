package com.kodnest.app.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodnest.app.entities.Employee;
import com.kodnest.app.services.EmployeeSevice;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	
	EmployeeSevice employeeSevice;
	
	

	public EmployeeController(EmployeeSevice employeeSevice) {
		super();
		this.employeeSevice = employeeSevice;
	}



	@GetMapping("/employees")
	public List<Employee> getAllEmployees(){
	return employeeSevice.getAllEmployees();
}
	@GetMapping("/employee/{uid}")
	public Employee getEmployeeById(@PathVariable("uid")int id) {
		return employeeSevice.getEmployee(id);
	}
	
	}
