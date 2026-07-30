package com.vcube.addservice.Modal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="address65")
@Data
public class Address {
	
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
	Integer id;
	String street;
	String city;
	String state;
	String country;
	Long pincode;
	
	
}
