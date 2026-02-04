package com.example.demo.rest;


import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.JwtService;
import com.example.demo.service.StudentService;

@RestController
public class Controller {
@Autowired
private StudentService st;
@Autowired
private AuthenticationManager authman;
@Autowired
private JwtService jwt;
@PostMapping("/lo")
public ResponseEntity<String> login(@RequestBody Student req){
	Student s=new Student();
	BeanUtils.copyProperties(req, s);
	System.out.println(s.getEmail()+" "+s.getPasswordHash());
	try {
        UsernamePasswordAuthenticationToken token =
                new UsernamePasswordAuthenticationToken(
                        s.getEmail(),
                        s.getPasswordHash()
                );

        Authentication auth = authman.authenticate(token);
        if(auth.isAuthenticated()) {
        	String jwtToken = jwt.generateToken(s.getEmail());
			return new ResponseEntity<>(jwtToken, HttpStatus.OK);
        }

        return new ResponseEntity<>("Failed",HttpStatus.BAD_REQUEST);

    } catch (Exception e) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body("Invalid credentials");
    }
}
@PostMapping("/register")
public ResponseEntity<String> reg(@RequestBody Student s){
	if(st.register(s)) {
	return new ResponseEntity<>("suceess",HttpStatus.OK);
	}
	else {
		return new ResponseEntity<>("Failed",HttpStatus.BAD_REQUEST);
	}
}
@GetMapping("/welcome")
public ResponseEntity<String> welcome(){
	return new ResponseEntity<String>("Welcome",HttpStatus.OK);
}
}
