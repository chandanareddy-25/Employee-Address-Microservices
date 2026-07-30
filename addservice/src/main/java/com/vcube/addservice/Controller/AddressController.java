package com.vcube.addservice.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.addservice.Modal.Address;
import com.vcube.addservice.Service.AddressService;

@RestController
public class AddressController {
	@Autowired
	AddressService addressService;
	
	@GetMapping("/getAddress/{id}")
	Address getAddressInfo(@PathVariable Integer id) {
		return addressService.findAddress(id);
	}
	 @GetMapping("/test")
	    public String test() {
	        return "Working";
}
}