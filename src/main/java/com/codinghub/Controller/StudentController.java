package com.codinghub.Controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codinghub.Entity.Student;
import com.codinghub.Service.StudentService;

@RestController
@RequestMapping("/students")

public class StudentController 
{
	@Autowired
	StudentService service;
	
	@PostMapping("/save")
	public String save (@RequestBody Student student)
	{
	 service.save(student);
	 return "Saved Successfully";
	}
	
	@GetMapping("/all") 
	public List<Student> findAll()
	{
	return service.findAll(); 
	}
	
	@GetMapping("/{id}")
	public Student  findById(@PathVariable int id)
	{
		return service.findById(id);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public  String delete (@PathVariable int id)
	{
		return service.delete(id);
		
	}
	
	@GetMapping("/name/{name}")
	public Object findByName(@PathVariable String name)
	{
		List<Student> student = service.findByName(name);
		if(student.isEmpty())
		{
			return "Student Data Not Found";
		}
		return student;
	
     }
	
	@PutMapping("/update/{id}")
	public Student update(@PathVariable int id, @RequestBody Student student)
	{
	    student.setId(id);
	    return service.save(student);
	}
}
































