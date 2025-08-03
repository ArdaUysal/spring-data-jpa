package com.ardauysal.controller;

import java.util.List;

import com.ardauysal.dto.DtoEmployee;

public interface IEmployeeController {
	
	public List<DtoEmployee> findAllEmployees();
}
