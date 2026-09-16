package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.service.JwtTokenService;

@RestController
public class SessionController {

	@Autowired
	JwtTokenService jwtTokenService;
	
	@PostMapping("/public/login")
	public String login(String email,String password) {
		//email password ? 
		String token = jwtTokenService.generateToken(email);
		return token;
	}
}


//api --> public{signup login forgetpassword} , private{after login}