package com.vcube.empservice.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.empservice.model.Employee;
import com.vcube.empservice.response.EmployeeResponse;
import com.vcube.empservice.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	EmployeeService employeeService;
	
	@GetMapping("/getEmp/{id}")
	 EmployeeResponse getEmpDetails(@PathVariable Integer id) {
		return employeeService.getEmpDetails(id);
	}

}
