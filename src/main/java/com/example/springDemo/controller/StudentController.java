package com.example.springDemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.springDemo.dto.ApiResponse;
import com.example.springDemo.dto.LoginRequest;
import com.example.springDemo.entity.Student;
import com.example.springDemo.services.StudentServices;

@RestController
public class StudentController {
	
	@Autowired
	private StudentServices studentServices;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registration(@RequestBody Student student) {
        ApiResponse response = studentServices.Studentregister(student);
        if ("error".equals(response.getStatus())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody LoginRequest loginRequest) {
        ApiResponse response = studentServices.StudentLogin(loginRequest.getEmail(), loginRequest.getPassword());
        if ("error".equals(response.getStatus())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
	
}
