package com.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.demo.model.Employee;

public interface EmployeeDao extends JpaRepository<Employee, Integer> {
	
	@Query(value = "from Employee order by id desc")
	List<Employee>findAll();
	
	Employee save(Employee e);
	
	@Query(value = "delete from Employee where id=?1",nativeQuery = true)
	@Modifying
	int deleteById(int id);
	
	Employee findByid(int id);
	
	@Query(value = "select id,name,designation,company,salary from Employee where id like %?1% or name like %?1% or designation like %?1% or company like %?1% or salary like %?1%",nativeQuery = true)
	List<Employee> findByAny(String s1);
	
	@Query(value = "select image from Employee where id=?1",nativeQuery = true)
	byte[] findImageById(int id);
	
	@Query(value = "select document from Employee where id=?1",nativeQuery = true)
	byte[] findDocumentById(int id);
	
	

}
