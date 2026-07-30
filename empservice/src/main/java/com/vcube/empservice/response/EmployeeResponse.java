
package com.vcube.empservice.response;

import lombok.Data;

@Data
public class EmployeeResponse {
	
	private Integer id;
	private String name;
	private String email;
	private String age;
	
	AddressResponse addressResponse;
	

}
