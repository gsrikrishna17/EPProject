package com.klef.project.service;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.klef.project.models.Event;
import com.klef.project.models.Student;

@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class StudentServiceImp implements StudentService{


  
	@Override
	public String addStudent(Student student) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
		em.persist(student);
        em.getTransaction().commit();
		
		em.close();
		emf.close();
		return "Student Registered Successfully";
	}

	@Override
	public Student checkstudentlogin(String email, String password) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		Query qry=em.createQuery("select s from Student s where s.email=? and s.password=?");
		qry.setParameter(1,email);
		qry.setParameter(2, password);
		Student student = null;
		if(qry.getResultList().size()>0)
		{
			student=(Student) qry.getSingleResult();
		}
		em.close();
		emf.close();
		return student;
	}

	@Override
	public Student viewstudentbyid(int sid) 
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		Student stu=em.find(Student.class, sid);
		if(stu==null)
		{
			em.close();
			emf.close();
			return null;
		}
		em.close();
		emf.close();	
		return stu;
	}

	@Override
	public String updateprofile(Student student) 
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
		Student stu=em.find(Student.class, student.getId());
		stu.setName(student.getName());
		stu.setContactno(student.getContactno());
		stu.setPassword(student.getPassword());
        em.getTransaction().commit();
        em.close();
		emf.close();
		
		return "Updated Successfully";
	}
	
	@Override
	public String updatestudent(Student student) 
	{
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		em.getTransaction().begin();
		
		Student s=em.find(Student.class,student.getId());
		s.setName(student.getName());
		s.setDepartment(student.getDepartment());
		s.setContactno(student.getContactno());
		s.setEmail(student.getEmail());
		s.setPassword(student.getPassword());
        em.getTransaction().commit();
        em.close();
		emf.close();
		return "Updated Successfully";
	}

	@Override
	public void updateStudent(Student student) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		em.getTransaction().begin();
	        em.merge(student);
	        em.getTransaction().commit();
	}

	

	
	

}
