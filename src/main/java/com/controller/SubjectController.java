package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.dto.SubjectDTO;
import com.entity.SubjectEntity;
import com.repository.SubjectRepository;
import com.service.SubjectService;
import com.util.JwtUtil;

import jakarta.validation.Valid;

@RestController
public class SubjectController {

	@Autowired
	SubjectRepository subjectRepository;

	@Autowired
	JwtUtil util;
	
	@Autowired
	SubjectService subjectService;

	// subject add
	@PostMapping("subjects")
	public ResponseEntity<SubjectDTO> addSubject(@Valid @RequestBody SubjectDTO subject,@RequestHeader("Authorization") String token) {

		
		if(util.validateToken(token)==false) {
			return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
		}
		// validation
		// duplicate check

		subjectService.addSubject(subject);
		return new ResponseEntity<>(subject, HttpStatus.CREATED);
		
	}

	@GetMapping("/subjects")
	public List<SubjectEntity> getAllSubject() {
		List<SubjectEntity> allSubjects = subjectRepository.findAll();

		return allSubjects;
	}

	@GetMapping("/subjects/{subjectId}")
	public SubjectEntity getSubject(@PathVariable Integer subjectId) {

		return subjectService.getSubjectById(subjectId);

	}// status code

	@DeleteMapping("/subjects/{subjectId}")
	public String deleteSubject(@PathVariable Integer subjectId) {
		subjectRepository.deleteById(subjectId);
		return "Subject Deleted Successfully";
	}

}
