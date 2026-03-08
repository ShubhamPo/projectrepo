package com.example.demo.GlobalExHandling;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.demo.Exception.EmployeeException;
@ControllerAdvice
public class globalHandler{
	@ExceptionHandler(exception = EmployeeException.class)
	
 ResponseEntity handler(EmployeeException ee) {
	return new ResponseEntity (ee.getMessage(),ee.getStatus());
		
	}

}
