package com.ardauysal.services;

import java.util.List;

import com.ardauysal.dto.DtoEmployee;

public interface IEmployeeService {
	
	public List<DtoEmployee> findAllEmployees();
}
