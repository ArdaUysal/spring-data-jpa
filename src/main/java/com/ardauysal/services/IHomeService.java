package com.ardauysal.services;

import com.ardauysal.dto.DtoHome;

public interface IHomeService {
	
	public DtoHome findHomeById(Long id);
}
