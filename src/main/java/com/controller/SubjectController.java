package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.entity.SubjectEntity;
import com.repository.SubjectRepository;
import com.service.SubjectService;

@RestController
public class SubjectController {

	@Autowired
	SubjectRepository subjectRepository;

	@Autowired
	SubjectService subjectService;
	
	// subject add
	@PostMapping("/subjects")
	public SubjectEntity addSubject(@RequestBody SubjectEntity subjectEntity) {

		//	validation
		// duplicate check
		
		subjectRepository.save(subjectEntity);// insert query
		return subjectEntity;
	}

	@GetMapping("/subjects")
	public List<SubjectEntity> getAllSubject() {
		List<SubjectEntity> allSubjects = subjectRepository.findAll();

		return allSubjects;
	}

	@GetMapping("/subjects/{subjectId}")
	public SubjectEntity getSubject(@PathVariable Integer subjectId) {

		return subjectService.getSubjectById(subjectId);
		
	}//status code

	@DeleteMapping("/subjects/{subjectId}")
	public String deleteSubject(@PathVariable Integer subjectId) {
		subjectRepository.deleteById(subjectId);
		return "Subject Deleted Successfully";
	}

}
