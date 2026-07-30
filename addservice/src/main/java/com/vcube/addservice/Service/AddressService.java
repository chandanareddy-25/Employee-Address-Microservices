package com.vcube.addservice.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.addservice.Modal.Address;
import com.vcube.addservice.Repo.AddressServiceRepo;

@Service
public class AddressService {
	
	
	@Autowired
	AddressServiceRepo addressServiceRepo;
	
	public Address findAddress(Integer id) {
		return addressServiceRepo.findAddressByEmployeeId(id).orElseThrow();
	}

}
