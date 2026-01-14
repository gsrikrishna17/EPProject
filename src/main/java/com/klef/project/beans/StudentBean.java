package com.klef.project.beans;

import java.io.IOException;
import java.util.List;

import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.klef.project.models.Event;
import com.klef.project.models.Student;
import com.klef.project.service.EventService;
import com.klef.project.service.StudentService;

@ManagedBean(name="studentbean", eager = true)
public class StudentBean {
    @EJB(lookup="java:global/EPProject/StudentServiceImp!com.klef.project.service.StudentService")
    private StudentService studentService;

    private int id;
    private String name;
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
    public String getName() {

        return name;
    }
    public void setName(String name) {
        this.name = name;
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
   
	public String addStudent()throws IOException
    {
    	Student s=new Student();
    	s.setId(id);
    	s.setName(name);
    	s.setGender(gender);
    	s.setContactno(contactno);
    	s.setDepartment(department);
    	s.setEmail(email);
    	s.setPassword(password);
    	
    	studentService.addStudent(s);
    	return "studentreg.jsf?faces-redirect=true";
    }
	public void studentlogin()throws IOException
	{
		FacesContext facesContext = FacesContext.getCurrentInstance();
        ExternalContext externalContext = facesContext.getExternalContext();
        HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();
        HttpServletResponse response = (HttpServletResponse) externalContext.getResponse();
        Student student=studentService.checkstudentlogin(email, password);
        if(student!=null)
        {
			HttpSession session=request.getSession();
			session.setAttribute("student", student);
			response.sendRedirect("studenthome.jsp");
        }
	}
	public String update()
	{
		Student stu=studentService.viewstudentbyid(id);
		if(stu!=null)
		{
			Student s=new Student();
			s.setId(id);
			s.setName(name);
			s.setContactno(contactno);
			s.setDepartment(department);
			s.setEmail(email);
			s.setPassword(password);
			
			studentService.updateprofile(s);
			
			return "updatestudent.jsf?faces-redirect=true";
		}
		else
		{
			return "studentupdatefailed.jsf";
		}
	}
	
	
	
   
}
