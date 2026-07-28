package com.example.StudentManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StudentManagementSystem.Model.Student;
import com.example.StudentManagementSystem.service.StudentServiceImpl;

@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	private StudentServiceImpl impl;
	
	@PostMapping("/reg-stu")
	public ResponseEntity<String> registerStu(@RequestBody Student st) {
		Student s=impl.register_Student(st);
		return new ResponseEntity<String>("Student Data Added sucessfully",HttpStatus.CREATED);
	}
	@GetMapping("/get-students")
	public ResponseEntity<List> getStudents(){
		List<Student> list=impl.getAllStudents();
		return new ResponseEntity<List>(list,HttpStatus.OK);
		
	}

}
