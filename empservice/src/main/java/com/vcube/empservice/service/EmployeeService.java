package com.vcube.empservice.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.vcube.empservice.model.Employee;
import com.vcube.empservice.repository.EmployeeRepo;
import com.vcube.empservice.response.AddressResponse;
import com.vcube.empservice.response.EmployeeResponse;

@Service
public class EmployeeService {
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private EmployeeRepo employeeRepo;
	
	@Autowired
	private RestTemplate restTemplate;
	
	
	public EmployeeResponse getEmpDetails(Integer id){
		Employee employee= employeeRepo.findById(id).orElseThrow();
		EmployeeResponse employeeResponse=mapper.map(employee,EmployeeResponse.class);
		AddressResponse addressResponse=restTemplate.getForObject("http://localhost:8082/getAddress/{id}",AddressResponse.class,id);
		employeeResponse.setAddressResponse(addressResponse);
		System.out.println(addressResponse);
		return employeeResponse;
	}

}
