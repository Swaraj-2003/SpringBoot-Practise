package com.upgrad.myspringbootapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.upgrad.myspringbootapp.entity.Student;
import com.upgrad.myspringbootapp.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	StudentService studentService;

	@RequestMapping("/saveStudent")
	public Student saveStudent() {
		Student s1 = new Student();
		s1.setName("Virat");
		s1.setMarks(99.5);
		Student s = studentService.saveStudent1(s1);
		return s;
	}
}
