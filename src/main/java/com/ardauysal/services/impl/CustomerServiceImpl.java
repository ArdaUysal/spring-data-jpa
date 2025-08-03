package com.ardauysal.services.impl;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ardauysal.dto.DtoAddress;
import com.ardauysal.dto.DtoCustomer;
import com.ardauysal.entities.Address;
import com.ardauysal.entities.Customer;
import com.ardauysal.repository.CustomerRepository;
import com.ardauysal.services.ICustomerService;

@Service
public class CustomerServiceImpl implements ICustomerService{

	@Autowired
	private CustomerRepository customerRepository;
	
	@Override
	public DtoCustomer findCustomerById(Long id) {
		
		DtoCustomer dtoCustomer = new DtoCustomer();
		DtoAddress dtoAddress = new DtoAddress();
		
		Optional<Customer> optional = customerRepository.findById(id);
		if(optional.isEmpty()) {
			System.out.println("Null dönüyor");
			return null;
		}
		
		Customer customer = optional.get();
		Address address = optional.get().getAddress();
		
		BeanUtils.copyProperties(customer, dtoCustomer);
		BeanUtils.copyProperties(address, dtoAddress);
		
		dtoCustomer.setAddress(dtoAddress);
		return dtoCustomer;
	}
	
	
}
