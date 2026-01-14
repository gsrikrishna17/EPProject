package com.klef.project.service;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import com.klef.project.models.Faculty;

@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class FacultyServiceImp implements FacultyService{

	@Override
	public String addfaculty(Faculty faculty) 
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
		em.persist(faculty); 
		em.getTransaction().commit();
		
		em.close();
		emf.close();
		return "Faculty Registered Successfully";
	}

	@Override
	public Faculty checkfacultylogin(String email, String password) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		Query qry=em.createQuery("select f from Faculty f where f.email=? and f.password=?");
		qry.setParameter(1,email);
		qry.setParameter(2, password);
		Faculty faculty=null;
		if(qry.getResultList().size()>0)
		{
			faculty=(Faculty) qry.getSingleResult();
		}
		em.close();
		emf.close();
		return faculty;
	}

	@Override
	public String updateprofile(Faculty faculty) 
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
		
		Faculty f=em.find(Faculty.class, faculty.getId());
		f.setUsername(faculty.getUsername());
		f.setContactno(faculty.getContactno());
		f.setPassword(faculty.getPassword());
		em.getTransaction().commit();
		em.close();
		emf.close();
		return "Updated Sucessfully";
	}

	@Override
	public Faculty viewfacbyid(int fid) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		
		Faculty f=em.find(Faculty.class,fid);
		if(f==null)
		{
			em.close();
			emf.close();
			return null;
		}
		em.close();
		emf.close();
		return f;
	}
	@Override
	public String updatefaculty(Faculty faculty) 
	{
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		em.getTransaction().begin();
		Faculty f=em.find(Faculty.class,faculty.getId());
		f.setUsername(faculty.getUsername());
		f.setDepartment(faculty.getDepartment());
		f.setContactno(faculty.getContactno());
		f.setEmail(faculty.getEmail());
		f.setPassword(faculty.getPassword());
		em.getTransaction().commit();
		em.close();
		emf.close();
		return "Updated Successfully";
	}


	

}
