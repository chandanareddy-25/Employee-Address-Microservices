package com.vcube.addservice.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.vcube.addservice.Modal.Address;

@Repository
public interface AddressServiceRepo extends JpaRepository<Address,Integer> {
	
	
@Query(nativeQuery=true,value="SELECT ad.id,ad.city,ad.state,ad.street,ad.country,ad.pincode FROM address65 ad join employee65 emp on emp.id=ad.id where ad.id=:id")
Optional<Address> findAddressByEmployeeId(@Param("id") int id);
}
