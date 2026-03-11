package com.codinghub.Service;

import java.util.List;
import com.codinghub.Entity.Student;

public interface StudentService 

{

	Student save(Student student);

	List<Student> findAll();

	Student findById(int id);

	String delete(int id);

	List<Student> findByName(String name);

}
