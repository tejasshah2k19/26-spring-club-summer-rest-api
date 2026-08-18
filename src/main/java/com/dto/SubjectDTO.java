package com.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class SubjectDTO {

	
	@Min(value = 1)
	@Max(value = 100000)
	@Pattern(regexp = "[0-9]+")
	Integer subjectId;
	
	@NotBlank(message = "Please Enter SubjectName")
	@Pattern(regexp = "[a-zA-z]+")
	String subjectName;

	
	//abc 
	//-1
	
	
	public Integer getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(Integer subjectId) {
		this.subjectId = subjectId;
	}

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

}
