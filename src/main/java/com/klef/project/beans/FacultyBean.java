package com.klef.project.beans;



import java.io.IOException;

import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


import com.klef.project.models.Faculty;
import com.klef.project.service.FacultyService;

@ManagedBean(name = "facultybean",eager = true)

public class FacultyBean 
{
	@EJB(lookup="java:global/EPProject/FacultyServiceImp!com.klef.project.service.FacultyService")
	FacultyService facultyservice;
	
	private int id;
	private String username;
	private String gender;
	private String department;
	private String email;
	private String contactno;
	private String password;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getContactno() {
		return contactno;
	}
	public void setContactno(String contactno) {
		this.contactno = contactno;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String addfaculty() throws IOException
	{
		
		Faculty f=new Faculty();
		f.setId(id);
		f.setUsername(username);
		f.setGender(gender);
		f.setDepartment(department);
		f.setEmail(email);
		f.setContactno(contactno);
		f.setPassword(password);
		
		facultyservice.addfaculty(f);
		
		
		return "facultyreg.jsf?faces-redirect=true";
		
	}
	public void checkfacultylogin() throws IOException
	{
		FacesContext facesContext = FacesContext.getCurrentInstance();
        ExternalContext externalContext = facesContext.getExternalContext();
        HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();
        HttpServletResponse response = (HttpServletResponse) externalContext.getResponse();
		Faculty faculty=facultyservice.checkfacultylogin(email, password);
		
		if(faculty!=null)
		{
			HttpSession session=request.getSession();
			session.setAttribute("faculty", faculty);
			response.sendRedirect("facultyhome.jsp");
		}
	}
	
	public String update()
	{
		Faculty fac=facultyservice.viewfacbyid(id);
		if(fac!=null)
		{
			Faculty f=new Faculty();
			f.setId(id);
			f.setUsername(username);
			f.setContactno(contactno);
			f.setDepartment(department);
			f.setPassword(password);
			f.setEmail(email);
			
			facultyservice.updatefaculty(f);
			return "updatefaculty.jsf?faces-redirect=true";
		}
		else
		{
			return "facultyupdatefailed.jsf";
		}
	}
	 
}
