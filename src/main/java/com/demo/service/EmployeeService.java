package com.demo.service;

import java.util.List;

import com.demo.model.Employee;

public interface EmployeeService {
	List<Employee>findAll();
	
	Employee save(Employee e);
	
	int deleteById(int id);
	
	Employee findByid(int id);
	
	List<Employee> findByAny(String s1);
	
	byte[] findImageById(int id);
	
	byte[] findDocumentById(int id);

}
