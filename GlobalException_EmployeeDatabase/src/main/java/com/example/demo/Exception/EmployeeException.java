package com.example.demo.Exception;

import org.springframework.http.HttpStatus;

public class EmployeeException extends RuntimeException {
	
	private String message;
	public HttpStatus status;
	
	
	public String getMessage() {
		return message;
	}
	public HttpStatus getStatus() {
		return status;
	}
	
	public EmployeeException(String message, HttpStatus status) {
		
		this.message = message;
		this.status = status;
	}
	
	 

}
