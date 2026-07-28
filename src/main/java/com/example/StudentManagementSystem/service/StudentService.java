package com.example.StudentManagementSystem.service;

import java.util.List;

import com.example.StudentManagementSystem.Model.Student;

public interface StudentService {
	public Student register_Student(Student st);
	public List<Student> getAllStudents();

}
