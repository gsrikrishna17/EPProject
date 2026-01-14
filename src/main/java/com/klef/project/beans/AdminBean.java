package com.klef.project.beans;

import java.io.IOException;
import java.util.List;

import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.klef.project.models.Admin;
import com.klef.project.models.Faculty;
import com.klef.project.models.Student;
import com.klef.project.service.AdminService;
import com.klef.project.service.FacultyService;

@ManagedBean(name="adminbean",eager = true)

public class AdminBean 
{
	@EJB(lookup = "java:global/EPProject/AdminServiceImp!com.klef.project.service.AdminService")
	AdminService adminservice;

	private String username;
	private String password;
	
	
	private List<Faculty>faclist;
	private List<Student>stulist;
	

	public List<Faculty> getFaclist() {
		return adminservice.viewallfaculty();
	}
	public void setFaclist(List<Faculty> faclist) {
		this.faclist = faclist;
	}
	public String getUsername() 
	{
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	 public void validateadminlogin() throws IOException {
	        FacesContext facesContext = FacesContext.getCurrentInstance();
	        ExternalContext externalContext = facesContext.getExternalContext();
	        HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();
	        HttpServletResponse response = (HttpServletResponse) externalContext.getResponse();

	        Admin admin = adminservice.checkadminlogin(username, password);

	        if (admin != null) {
	            HttpSession session = request.getSession();
	            session.setAttribute("admin", admin);
	            response.sendRedirect("adminhome.jsp");
	        } else {
	            response.sendRedirect("adminloginfail.jsf");
	        }
	    }
	 public String deletefaculty(int fid)
	 {
		 adminservice.deletefaculty(fid);
		 return "viewallfaculty.jsf";
	 }
	public List<Student> getStulist() {
		return adminservice.viewallstudents();
	}
	public void setStulist(List<Student> stulist) {
		this.stulist = stulist;
	}
	public String deletestudent(int sid)
	{
		adminservice.deletestudent(sid);
		return "viewallstudents.jsf";
	}
	
	 
}
