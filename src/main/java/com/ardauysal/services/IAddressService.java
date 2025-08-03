package com.ardauysal.services;

import com.ardauysal.dto.DtoAddress;

public interface IAddressService {
	
	public DtoAddress findAddressById(Long id);
}
