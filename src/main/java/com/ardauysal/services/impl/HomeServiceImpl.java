package com.ardauysal.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ardauysal.dto.DtoHome;
import com.ardauysal.dto.DtoRoom;
import com.ardauysal.entities.Home;
import com.ardauysal.entities.Room;
import com.ardauysal.repository.HomeRepository;
import com.ardauysal.services.IHomeService;

@Service
public class HomeServiceImpl implements IHomeService{

	@Autowired
	private HomeRepository homeRepository;
	
	@Override
	public DtoHome findHomeById(Long id) {
		DtoHome dtoHome = new DtoHome();
		Optional<Home> optional = homeRepository.findById(id);
		
		if(optional.isEmpty()) {
			return null;
		}
		
		Home dbHome = optional.get();
		List<Room> dbRooms = optional.get().getRoom();
		
		BeanUtils.copyProperties(dbHome, dtoHome);
		if(dbRooms != null && !dbRooms.isEmpty()) {
			for (Room room : dbRooms) {
				DtoRoom dtoRoom = new DtoRoom();
				BeanUtils.copyProperties(room, dtoRoom);
				dtoHome.getRoom().add(dtoRoom);
			}
		}
		return dtoHome;
	}

}
