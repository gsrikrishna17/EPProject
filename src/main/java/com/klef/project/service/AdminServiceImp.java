package com.klef.project.service;



import java.util.List;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.klef.project.models.Admin;
import com.klef.project.models.Faculty;
import com.klef.project.models.Student;


@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class AdminServiceImp implements AdminService
{

	@Override
	public Admin checkadminlogin(String username, String password) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		
	    Query qry = em.createQuery("select a from Admin a where a.username=? and a.password=?  ");
		qry.setParameter(1,username);
		qry.setParameter(2,password);
		Admin admin=null;
		if(qry.getResultList().size()>0)
		{
			admin=(Admin) qry.getSingleResult();
		}
		em.close();
		emf.close();
		return admin;
	}

	@Override
	public List<Faculty> viewallfaculty() {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		
		Query qry=em.createQuery("select f from Faculty f");
		List<Faculty> faclist=qry.getResultList();
		em.close();
		emf.close();
		return faclist;
	}

	@Override
	public String deletefaculty(int fid) 
	{
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		
		em.getTransaction().begin();
		Faculty f=em.find(Faculty.class, fid);
		em.remove(f);
		
		em.getTransaction().commit();
		// TODO Auto-generated method stub
		return "Deleted Successfully";
	}

	@Override
	public List<Student> viewallstudents() 
	{
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		Query qry=em.createQuery("select s from Student s");
		List<Student>student=qry.getResultList();
		em.close();
		emf.close();
		return student;
	}

	@Override
	public String deletestudent(int sid) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		em.getTransaction().begin();
		Student student=em.find(Student.class, sid);
		em.remove(student);
		em.getTransaction().commit();
		return "Deleted Successfully";
	}

	

	

	


}
