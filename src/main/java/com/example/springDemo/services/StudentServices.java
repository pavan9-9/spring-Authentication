package com.example.springDemo.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.springDemo.dto.ApiResponse;
import com.example.springDemo.entity.Student;
import com.example.springDemo.repository.StudentRepo;
import com.example.springDemo.security.JwtUtil;

@Service
public class StudentServices {

	@Autowired
	private StudentRepo studentRepo;

	@Autowired
	private JwtUtil jwtutil;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public ApiResponse Studentregister(Student student) {
		Optional<Student> existingStudent = studentRepo.findByEmail(student.getEmail());
		if (existingStudent.isPresent()) {
			return new ApiResponse("error", "student already exists");
		}

		student.setPassword(passwordEncoder.encode(student.getPassword())); // ✅ encode password
		studentRepo.save(student);
		return new ApiResponse("success", "student registered successfully");
	}

	public ApiResponse StudentLogin(String email, String password) {
		Optional<Student> std = studentRepo.findByEmail(email);
		if (std.isPresent()) {
			if (passwordEncoder.matches(password, std.get().getPassword())) {
				 String token = jwtutil.generateToken(email);
				return new ApiResponse("success", "login successful",token);
			} else {
				return new ApiResponse("error", "invalid credentials");
			}
		} else {
			return new ApiResponse("error", "student not found");
		}
	}

}
