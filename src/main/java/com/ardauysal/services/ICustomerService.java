package com.ardauysal.services;

import com.ardauysal.dto.DtoCustomer;

public interface ICustomerService {
	
	public DtoCustomer findCustomerById(Long id);
}
