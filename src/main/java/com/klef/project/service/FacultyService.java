package com.klef.project.service;

import javax.ejb.Remote;

import com.klef.project.models.Faculty;

@Remote
public interface FacultyService 
{
	public String addfaculty(Faculty faculty);
	public Faculty checkfacultylogin(String email,String password);
	public Faculty viewfacbyid(int fid);
	public String updateprofile(Faculty faculty);
	public String updatefaculty(Faculty faculty);
}
