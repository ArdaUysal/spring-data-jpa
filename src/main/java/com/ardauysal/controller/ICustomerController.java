package com.ardauysal.controller;

import com.ardauysal.dto.DtoCustomer;

public interface ICustomerController {
	
	public DtoCustomer findCustomerById(Long id);
}
