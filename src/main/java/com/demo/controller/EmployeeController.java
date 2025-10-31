package com.demo.controller;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.demo.model.Employee;
import com.demo.service.EmployeeService;

import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServletResponse;
@Controller
@MultipartConfig(maxFileSize = 999999999,maxRequestSize = 999999999)
public class EmployeeController {
	
	@Autowired
	private EmployeeService es;
	
	@GetMapping(value="/")
	public ModelAndView m1(ModelAndView m)
	{
		m.addObject("employees", es.findAll());
		m.setViewName("index.jsp");
		return m;
	}
    
	@PostMapping(value = "/req1")
	public ModelAndView m2(ModelAndView m,int id,String name,String designation,String company,double salary, String b1, MultipartFile image,MultipartFile document) throws IOException
	{
		if(b1.equalsIgnoreCase("add"))
		{
			Employee e = new Employee();
			e.setName(name);
			e.setDesignation(designation);
			e.setCompany(company);
			e.setSalary(salary);
			e.setImage(image.getBytes());
			e.setDocument(document.getBytes());
			e=es.save(e);
			if(e==null)
				m.addObject("msg", "employee not inserted!!!");
			else
				m.addObject("msg", "employee inserted successfully");
			m1(m);
			
		}else if(b1.equalsIgnoreCase("delete"))
		{
			id = es.deleteById(id);
				m.addObject("msg",(id!=0)? "employee deleted Successfully" : "employee not found!!!");
			m1(m);
			
		}else if(b1.equalsIgnoreCase("display"))
		{
			Employee e = es.findByid(id);
			if(e!=null){
				m.addObject("employee", e);
				m.setViewName("first.jsp");
			}else{
				m.addObject("msg", "employee not found!!!");
			    m1(m);
			}
			
		}else if(b1.equalsIgnoreCase("update"))
		{
			Employee e = new Employee();
			e.setId(id);
			e.setName(name);
			e.setDesignation(designation);
			e.setCompany(company);
			e.setSalary(salary);
			e.setImage((image.getSize()==0)?es.findImageById(id):image.getBytes());
			e.setDocument((document.getSize()==0)?es.findDocumentById(id):document.getBytes());
		    es.save(e);
		    m.addObject("msg", "employee updated Successfully");
		    m1(m);
		}
		return m;
	}
	
	@GetMapping(value = "/req2")
	public ModelAndView m3(ModelAndView m,String s1)
	{
		List<Employee> list = es.findByAny(s1);
		if(list.isEmpty())
		{
			m.addObject("msg1", "record not found!!!");
			m1(m);
		}
		else
		{
			m.addObject("employees", list);
			m.addObject("msg1", "record found");
			m.setViewName("index.jsp");
		}
		return m;
	}
	
	@GetMapping(value = "/findimagebyid/{id}")
	public void m4(@PathVariable int id,HttpServletResponse res) throws IOException
	{
	     byte[] image = es.findImageById(id);
	     OutputStream ol = res.getOutputStream();
	     res.setContentType("image/jpeg");
	     ol.write(image);
	     ol.flush();
	     ol.close();
	}
	
	@GetMapping(value = "/finddocumentbyid/{id}")
	public void m5(@PathVariable int id,HttpServletResponse res) throws IOException
	{
	     byte[] image = es.findDocumentById(id);
	     OutputStream ol = res.getOutputStream();
	     res.setContentType("application/pdf");
	     ol.write(image);
	     ol.flush();
	     ol.close();
	}
	
	@GetMapping(value = "/deletebyid")
	public ModelAndView m6(int id,ModelAndView m)
	{
		id=es.deleteById(id);
		m.addObject("msg",(id!=0)? "employee deleted Successfully" : "employee not found!!!");
		m1(m);
		return m;
	}
	
	@GetMapping(value = "/findbyid")
	public ModelAndView m7(int id,ModelAndView m)
	{
		Employee e = es.findByid(id);
		if(e!=null)
		{
			m.addObject("employee", e);
			m.setViewName("first.jsp");
		}else{
		    m1(m);
		}
		return m;
	}
}

   


/*System.out.println("image:");
System.out.println("-----------");
System.out.println(image.getSize());
System.out.println(image.getName());
System.out.println(image.getOriginalFilename());
System.out.println(image.getContentType());

System.out.println("------------");
System.out.println("Document:");
System.out.println("------------");
System.out.println(document.getSize());
System.out.println(document.getName());
System.out.println(document.getOriginalFilename());
System.out.println(document.getContentType());

m1(m);
System.out.println(id);
System.out.println(name);
System.out.println(designation);
System.out.println(company);
System.out.println(salary);
System.out.println(image.getOriginalFilename());
System.out.println(document.getOriginalFilename());
if(b1.equalsIgnoreCase("add"))
{
	if(!e.getName().isBlank()&&!e.getDesignation().isBlank()&&!e.getCompany().isBlank()&&e.getSalary()!=0)
	{
		e = es.save(e);
		if(e!=null)
			m.addObject("msg","Employee inserted Successfully");
		else
			m.addObject("msg","Employee Not inserted!!!");
		m1(m);
	}else
	{
		m.addObject("msg", "to insert Employee add all values!!!");
		m1(m);
	}
}else if(b1.equalsIgnoreCase("delete"))
{
	int check = es.deleteById(e.getId());
	if(check!=0)
		m.addObject("msg", "Employee deleted Successfully");
	else
		m.addObject("msg", "Employee not found");
	m1(m);
}else if(b1.equalsIgnoreCase("display"))
{
	e = es.findByid(e.getId());
	if(e==null)
	{
		m.addObject("msg", "Employee Not Found!!!");
		m1(m);
	}
	else
	{
		m.addObject("employee", e);
		m.setViewName("first.jsp");
	}
}else if(b1.equalsIgnoreCase("update"))
{
	es.save(e);
	m.addObject("msg", "Employee Updated Successfully");
	m1(m);
}*/
