package com.ardauysal.services;

import java.util.List;

import com.ardauysal.dto.DtoStudent;
import com.ardauysal.dto.DtoStudentIU;
import com.ardauysal.entities.Student;

public interface IStudentService {
	
	public DtoStudent saveStudent(DtoStudentIU student);
	
	public List<DtoStudent> getAllStudents();
	
	public DtoStudent getStudentById(Integer id);
	
	public void deleteStudent(Integer id);
	
	public DtoStudent updateStudent(Integer id, DtoStudentIU dtoStudentIU);
}
