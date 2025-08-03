package com.ardauysal.services.impl;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ardauysal.dto.DtoAddress;
import com.ardauysal.dto.DtoCustomer;
import com.ardauysal.entities.Address;
import com.ardauysal.repository.AddressRepository;
import com.ardauysal.services.IAddressService;

@Service
public class AddressServiceImpl implements IAddressService{

	@Autowired
	private AddressRepository addressRepository;
	
	@Override
	public DtoAddress findAddressById(Long id) {
		
		DtoAddress dtoAddress = new DtoAddress();
		Optional<Address> optional = addressRepository.findById(id);
		
		if(optional.isEmpty()) {
			return null;
		}
		 
		Address address = optional.get();
		BeanUtils.copyProperties(address, dtoAddress);
		
		DtoCustomer dtoCustomer = new DtoCustomer();
		dtoCustomer.setId(address.getCustomer().getId());
		dtoCustomer.setName(address.getCustomer().getName());
		
		//dtoCustomer.setAddress(dtoAddress);
		
		dtoAddress.setDtoCustomer(dtoCustomer);
		return dtoAddress;
	}
	
}
