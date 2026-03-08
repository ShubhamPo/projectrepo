package com.example.demo.controller;

import java.awt.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmpServiceImpl;

@RestController
public class EmployeeController {
	@Autowired
	EmpServiceImpl es;

	@PostMapping("add")
	ResponseEntity<String> addEmp(@RequestBody Employee e) {
		es.addEmp(e);

		return new ResponseEntity("emp added", HttpStatus.OK);

	}

	@GetMapping("get")
	ResponseEntity<Employee> getEmp(@PathVariable int id) {

		return new ResponseEntity(es.getEmp(id), HttpStatus.OK);
	}

	@DeleteMapping("delete")
	ResponseEntity<String> deleteEmp(@PathVariable int id) {
		es.deleteEmp(id);

		return new ResponseEntity("emp deleted", HttpStatus.OK);
	}
	
	@GetMapping("all")
	ResponseEntity<List> getAll(){
		return new ResponseEntity(es.getAll(), HttpStatus.OK);
	}
}
