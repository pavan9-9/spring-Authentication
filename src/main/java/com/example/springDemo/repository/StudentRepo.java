package com.example.springDemo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springDemo.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {

	Optional<Student> findByEmail(String email);
}
