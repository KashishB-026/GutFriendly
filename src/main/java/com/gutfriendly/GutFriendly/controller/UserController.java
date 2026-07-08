package com.gutfriendly.GutFriendly.controller;

import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gutfriendly.GutFriendly.dto.UserLoginDTO;
import com.gutfriendly.GutFriendly.model.UserDetails;
import com.gutfriendly.GutFriendly.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService service;
	
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody UserDetails user){

	    System.out.println("REGISTER API HIT");
	    System.out.println(user);

	    service.saveUser(user);

	    return ResponseEntity.ok("User Registered Successfully!");
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(
	        @RequestBody UserLoginDTO loginDTO) {

	    UserDetails user = service.login(loginDTO);

	    if(user == null) {

	        return ResponseEntity
	                .status(HttpStatus.UNAUTHORIZED)
	                .body(Map.of("message","Invalid Phone Number or Password"));
	    }

	    return ResponseEntity.ok(Map.of("message","Login Successful"));
	}
	
}

