package com.upgrad.myspringbootapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.upgrad.myspringbootapp.entity.Student;
import com.upgrad.myspringbootapp.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	StudentService studentService;

	@PostMapping("/saveStudent")
	public Student saveStudent() {
		Student s1 = new Student();
		s1.setName("Virat");
		s1.setMarks(99.5);
		Student s = studentService.saveStudent1(s1);
		return s;
	}

	@GetMapping("/saveStudent1")
	public ResponseEntity<Student> saveStudent1() {
		Student s1 = new Student();
		s1.setName("Virat");
		s1.setMarks(99.5);
		Student s = studentService.saveStudent1(s1);
		return new ResponseEntity<Student>(s, HttpStatus.CREATED);
	}

	@PostMapping("/saveStudentUsingRequestParam")
	public ResponseEntity<Student> saveStudentUsingRequestParam(@RequestParam String name, @RequestParam double marks) {
		Student s1 = new Student();
		s1.setName(name);
		s1.setMarks(marks);

		Student s = studentService.saveStudent1(s1);

		return new ResponseEntity<Student>(s, HttpStatus.CREATED);
	}

	@PostMapping("/saveStudentUsingPathVariable/{name}/{marks}")
	public ResponseEntity<Student> saveStudentUsingPathVariable(@PathVariable String name, @PathVariable double marks) {
		Student s1 = new Student();
		s1.setName(name);
		s1.setMarks(marks);

		Student s = studentService.saveStudent1(s1);

		return new ResponseEntity<Student>(s, HttpStatus.CREATED);
	}

	@PostMapping("/saveStudentUsingRequestBody")
	public ResponseEntity<Student> saveStudentUsingRequestBody(@RequestBody Student s1) {

		Student s = studentService.saveStudent1(s1);

		return new ResponseEntity<Student>(s, HttpStatus.CREATED);
	}

	@PostMapping("/saveStudentUsingRequestBody1")
	public ResponseEntity<List<Student>> saveStudentUsingRequestBody1(@RequestBody List<Student> stud) {

		List<Student> s = studentService.saveStudents(stud);
		return new ResponseEntity<List<Student>>(s, HttpStatus.CREATED);
	}
}
