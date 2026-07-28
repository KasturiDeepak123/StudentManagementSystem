package com.example.StudentManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.StudentManagementSystem.Repo.UserRepository;
import com.example.StudentManagementSystem.UserEntity.User;

@Service
public class UserService {
	
	private final UserRepository repository;
	private final PasswordEncoder passwordEncode;
	public UserService(UserRepository repository,PasswordEncoder passwordEncode) {
		this.repository=repository;
		this.passwordEncode=passwordEncode;
		
	}
	public User saveUser(User user) {
		user.setPassword(passwordEncode.encode(user.getPassword()));
		return repository.save(user);
	}

}
