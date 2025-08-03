package com.ardauysal.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ardauysal.dto.DtoDepartment;
import com.ardauysal.dto.DtoEmployee;
import com.ardauysal.entities.Employee;
import com.ardauysal.repository.EmployeeRepository;
import com.ardauysal.services.IEmployeeService;

@Service
public class EmployeeServiceImpl implements IEmployeeService{

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	public List<DtoEmployee> findAllEmployees() {
		List<DtoEmployee> dtoEmployeeList = new ArrayList<>();
		
		List<Employee> employeeList = employeeRepository.findAll();
		if(!employeeList.isEmpty() && employeeList != null) {
			for (Employee employee : employeeList) {
				DtoEmployee dtoEmployee = new DtoEmployee();
				BeanUtils.copyProperties(employee, dtoEmployee);
				
				dtoEmployee.setDtoDepartment(new DtoDepartment(employee.getDepartment().getId(),employee.getDepartment().getDepartmentName()));
				
				dtoEmployeeList.add(dtoEmployee);
			}
		}
		
		return dtoEmployeeList;
	}
	
}
