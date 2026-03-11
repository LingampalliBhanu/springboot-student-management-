package com.codinghub.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codinghub.Entity.Student;
import com.codinghub.Repository.StudentRepo;
@Service
public class StudentServiceImpl implements StudentService
{
	@Autowired
	private StudentRepo repo;

	@Override
	public Student save(Student student) 
	{
		return repo.save(student);
	}
	
	
	@Override
	public List<Student> findAll() 
	{
		return repo.findAll();
	}
	
	@Override
	public Student findById(int id) 
	{
		return repo.findById(id).orElse(null);
	}

	@Override
	public String delete(int id) 
	{
		Optional<Student> opt=repo.findById(id);
		if(opt.isPresent())
		{
			Student st=opt.get();
			repo.delete(st);
			return "Student with id =" + id +"Deleted Successfully";
			
		} else
		return "Stduent does not exist";
	}

	
	@Override
	public List<Student> findByName(String name) 
	{
		return repo.findByName(name);
		
	}

}
