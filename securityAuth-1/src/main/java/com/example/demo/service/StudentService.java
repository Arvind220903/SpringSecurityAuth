package com.example.demo.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.repo;

@Service
public class StudentService implements UserDetailsService{
@Autowired
private BCryptPasswordEncoder encoder;
@Autowired
private repo r;
@Override
public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
	  Student student = r.findByEmail(email);

	    if (student == null) {
	        throw new UsernameNotFoundException("User not found: " + email);
	    }

	    return new User(
	            student.getEmail(),
	            student.getPasswordHash(),
	            Collections.emptyList()
	    );
	
}
public boolean register(Student s) {
	String pwd=encoder.encode(s.getPasswordHash());
	s.setPasswordHash(pwd);
	Student s1=r.save(s);
	return s1.getSid()!=null;
	
}


}
