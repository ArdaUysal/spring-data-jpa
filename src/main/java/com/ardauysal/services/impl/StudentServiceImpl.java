package com.ardauysal.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import com.ardauysal.dto.DtoCourse;
import com.ardauysal.dto.DtoStudent;
import com.ardauysal.dto.DtoStudentIU;
import com.ardauysal.entities.Course;
import com.ardauysal.entities.Student;
import com.ardauysal.repository.StudentRepository;
import com.ardauysal.services.IStudentService;

@Service
public class StudentServiceImpl implements IStudentService{

	@Autowired
	private StudentRepository studentRepository;
	
	@Override
	public DtoStudent saveStudent(DtoStudentIU dtoStudentIU) {
		// TODO Auto-generated method stubreturn null;
		DtoStudent response = new DtoStudent();
		Student student = new Student();
		BeanUtils.copyProperties(dtoStudentIU, student);
		
		Student dbStudent = studentRepository.save(student);
		BeanUtils.copyProperties(dbStudent, response);
		return response;
	}

	@Override
	public List<DtoStudent> getAllStudents() {
		List<DtoStudent> dtoList = new ArrayList<>();
		List<Student> studentList = studentRepository.findAllStudents();
		for (Student student : studentList) {
			DtoStudent dto = new DtoStudent();
			BeanUtils.copyProperties(student, dto);
			dtoList.add(dto);
		}
		return dtoList;
	}

	@Override
	public DtoStudent getStudentById(Integer id) {
		DtoStudent dtoStudent = new DtoStudent();
		Optional<Student> optional = studentRepository.findById(id);
		if(optional.isEmpty()) {
			return null;
		}
		
		Student dbStudent = optional.get();
		BeanUtils.copyProperties(dbStudent, dtoStudent);
		
		if(dbStudent.getCourses() != null && !dbStudent.getCourses().isEmpty()) {
			for (Course course : dbStudent.getCourses()) {
				DtoCourse dtoCourse = new DtoCourse();
				BeanUtils.copyProperties(course, dtoCourse);
				
				dtoStudent.getCourses().add(dtoCourse);
			}
		}
		
		
		return dtoStudent;
		
		
		
	 /*	DtoStudent dto = new DtoStudent();
		Optional<Student> optional = studentRepository.findStudentById(id); //Optional yapısı null olup olmadığını kontrol etmek için
		if(optional.isPresent()) { //değer var mı yoksa null mı diye kontrol ettik
			Student dbStudent = optional.get();
			BeanUtils.copyProperties(dbStudent, dto);
		}
		return dto; */
	}

	@Override
	public void deleteStudent(Integer id) {
		Optional<Student> optional = studentRepository.findById(id);
		if(optional.isPresent()) {
			studentRepository.delete(optional.get());
		}
	/*	Student dbStudent = getStudentById(id);
		if(dbStudent != null) {
			studentRepository.delete(dbStudent);
		} */
	}

	@Override
	public DtoStudent updateStudent(Integer id, DtoStudentIU dtoStudentIU) {
		DtoStudent dto = new DtoStudent();
		
		Optional<Student> optional = studentRepository.findById(id);
		
		if(optional.isPresent()) {
			Student dbStudent = optional.get();
			
			dbStudent.setFirstName(dtoStudentIU.getFirstName());
			dbStudent.setLastName(dtoStudentIU.getLastName());
			dbStudent.setBirthOfDate(dtoStudentIU.getBirthOfDate());
			
			Student updatedStudent = studentRepository.save(dbStudent);
			
			BeanUtils.copyProperties(updatedStudent, dto);
			return dto;
		}
		return null;
		
		/* DTO EKLENMEDEN ÖNCEKİ HALİ
		 * 
		 * Student dbStudent = getStudentById(id);
		if(dbStudent != null) {
			dbStudent.setFirstName(student.getFirstName());
			dbStudent.setLastName(student.getLastName());
			dbStudent.setBirthOfDate(student.getBirthOfDate());
			
			return studentRepository.save(dbStudent);
		}
		return null; */
	}
	
	

}
