package com.bean;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BatchBean {

	@NotBlank(message="please enter batch name")
	private String batchName;
	
	@NotBlank(message="please enter subject")
	private String subject;
	
	@NotBlank(message="please enter faculty name")
	private String facultyName;
	
	@NotNull(message="please enter total hours")
	private Integer totalHours;

	public String getBatchName() {
		return batchName;
	}

	public void setBatchName(String batchName) {
		this.batchName = batchName;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getFacultyName() {
		return facultyName;
	}

	public void setFacultyName(String facultyName) {
		this.facultyName = facultyName;
	}

	public Integer getTotalHours() {
		return totalHours;
	}

	public void setTotalHours(Integer totalHours) {
		this.totalHours = totalHours;
	}
	
}