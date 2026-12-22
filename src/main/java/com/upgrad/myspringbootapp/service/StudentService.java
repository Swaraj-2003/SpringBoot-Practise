package com.upgrad.myspringbootapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.upgrad.myspringbootapp.entity.Student;
import com.upgrad.myspringbootapp.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	StudentRepository studentRepository;

	public Student saveStudent1(Student s1) {
		return studentRepository.save(s1);
	}

}
