package com.ardauysal.controller;

import com.ardauysal.dto.DtoHome;

public interface IHomeController {
	
	public DtoHome findHomeById(Long id);
}
