package com.example.demo.service;

import java.awt.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.Exception.EmployeeException;
import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepo;
@Service
public class EmpServiceImpl implements EmployeeServiceInterface {
@Autowired
EmployeeRepo er;
	@Override
	public void addEmp(Employee e) {
		if(e.getAge()<20) {
			throw new EmployeeException("Please add the valid employee with the valid age...", HttpStatus.BAD_REQUEST);
		}
		er.save(e);
	}

	@Override
	public Employee getEmp(int id) {
		Optional<Employee> o = er.findById(id);
		
		if(o.isEmpty()) {
			throw new EmployeeException("Employee is not fount...", HttpStatus.BAD_REQUEST);
		}
		return o.get();
	}

	@Override
	public void deleteEmp(int id) {

		
		er.deleteById(id);
	
		
	}

	@Override
	public List getAll() {
	return (List)er.findAll();
	}

}
