package com.klef.project.service;

import java.util.List;

import javax.ejb.Remote;

import com.klef.project.models.Admin;
import com.klef.project.models.Faculty;
import com.klef.project.models.Student;

@Remote
public interface AdminService 
{
	public Admin checkadminlogin(String email,String password);
	public List<Faculty>viewallfaculty();
	public String deletefaculty(int fid);
	public List<Student>viewallstudents();
	public String deletestudent(int sid);
}
