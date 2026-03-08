package com.example.demo.service;

import java.awt.List;

import com.example.demo.entity.Employee;

public interface EmployeeServiceInterface {
	
	void addEmp(Employee e);

	Employee getEmp(int id);

	void deleteEmp(int id);

	List getAll();
}
