package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Student;
@Repository
public interface repo extends JpaRepository<Student, Integer>{

	public Student findByEmail(String email);

}
