package com.klef.project.service;

import java.util.List;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.transaction.Transactional;

import com.klef.project.models.Event;
import com.klef.project.models.Student;

@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class EventServiceImp implements EventService
{

	 

	@Override
	public String addEvent(Event event) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		
		em.getTransaction().begin();
		em.persist(event);
		em.getTransaction().commit();
		em.close();
		emf.close();

		return "Event Added Successfully";
            }

	@Override
	public List<Event> viewallevents() {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		
		
		Query qry=em.createQuery("select e from Event e");
		List<Event> event=qry.getResultList();

		em.close();
		emf.close();
		return event;
	}

	

	@Override
	public String deleteevent(long eid) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		
		em.getTransaction().begin();
		Event e=em.find(Event.class,eid);
		em.remove(e);
		em.getTransaction().commit();
		em.close();
		emf.close();
		return "Deleted Successfully";
	}

	@Override
	public Event findEventById(Long eventId) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		
		return em.find(Event.class ,eventId);
	}

	
    

	@Override
	public Student findStudentById(int studentId) {
		 EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		return em.find(Student.class, studentId);
		
	}

	@Override
    public void updateEvent(Event event) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
		EntityManager em=emf.createEntityManager();
		        em.getTransaction().begin();
        em.merge(event);
        em.getTransaction().commit();
    }
	 @Override
	    public List<Event> getAvailableEventsForStudent(int studentId) {
		 EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa");
			EntityManager em=emf.createEntityManager();
	        String jpql = "SELECT e FROM Event e WHERE e NOT IN (SELECT re FROM Student s JOIN s.registeredEvents re WHERE s.id = :studentId)";
	        return em.createQuery(jpql, Event.class)
	                            .setParameter("studentId", studentId)
	                            .getResultList();
	    }
	    
	
}
