package com.ardauysal.controller;

import java.util.List;

import com.ardauysal.dto.DtoStudent;
import com.ardauysal.dto.DtoStudentIU;
import com.ardauysal.entities.Student;

public interface IStudentController {
	
	public DtoStudent saveStudent(DtoStudentIU dtoStudentIU);
	
	public List<DtoStudent> getAllStudents();
	
	public DtoStudent getStudentById(Integer id);
	
	public void deleteStudent(Integer id);
	
	public DtoStudent updateStudent(Integer id, DtoStudentIU dtoStudentIU);
}
