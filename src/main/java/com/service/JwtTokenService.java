package com.service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.util.JwtUtil;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenService {

//	public static final String SECRET = "5367566859703373367639792F423F452848284D6251655468576D5A71347437";
 
	
	@Autowired
	JwtUtil jwt; 
	
	
	public String generateToken(String email) {
		return jwt.generateToken(email);
	}
}