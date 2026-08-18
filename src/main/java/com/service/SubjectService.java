package com.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.SubjectEntity;
import com.repository.SubjectRepository;

@Service
public class SubjectService {

	@Autowired
	SubjectRepository subjectRepository;

	public SubjectEntity getSubjectById(Integer subjectId) {
		Optional<SubjectEntity> op = subjectRepository.findById(subjectId);
		if (op.isPresent()) {
			SubjectEntity subjectEntity = op.get();
			return subjectEntity;
		} else {
			return null;
		}
	}
}
