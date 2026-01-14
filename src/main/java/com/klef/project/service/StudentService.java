package com.klef.project.service;

import java.util.List;

import javax.ejb.Remote;

import com.klef.project.models.Event;
import com.klef.project.models.Student;

@Remote
public interface StudentService 
{
	String addStudent(Student student);
	Student checkstudentlogin(String email,String password);
	Student viewstudentbyid(int sid);
	String updateprofile(Student student);
	public String updatestudent(Student student);
	void updateStudent(Student student);
	
}
