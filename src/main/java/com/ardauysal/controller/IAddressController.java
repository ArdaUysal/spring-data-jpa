package com.ardauysal.controller;

import com.ardauysal.dto.DtoAddress;


public interface IAddressController {
	public DtoAddress findAddressById(Long id);
}
