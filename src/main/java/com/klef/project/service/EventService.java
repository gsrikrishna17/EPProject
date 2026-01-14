package com.klef.project.service;

import java.util.List;

import javax.ejb.Remote;

import com.klef.project.models.Event;
import com.klef.project.models.Student;

@Remote
public interface EventService 
{
	public String addEvent(Event event);
	public List<Event>viewallevents();
	public String deleteevent(long eid);
	public Event findEventById(Long eventId);
	public Student findStudentById(int studentId);
	public void updateEvent(Event event);
	public List<Event> getAvailableEventsForStudent(int id);
	
}
