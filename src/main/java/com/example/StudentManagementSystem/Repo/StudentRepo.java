package com.example.StudentManagementSystem.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentManagementSystem.Model.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {

}
