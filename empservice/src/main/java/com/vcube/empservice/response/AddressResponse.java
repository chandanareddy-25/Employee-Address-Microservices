package com.vcube.empservice.response;

import lombok.Data;

@Data
public class AddressResponse {

	Integer id;
	String street;
	String city;
	String state;
	String country;
	Long pincode;
	
}
