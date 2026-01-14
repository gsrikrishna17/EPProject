package com.klef.project.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;
@Entity
@Table(name="student_table")
public class Student implements Serializable
{
	@Id
	private int id;
	@Column(name="student_name",nullable = false,length=50)
	private String name;
	@Column(name="student_gender",nullable = false,length=50)
	private String gender;
	@Column(name="student_department",nullable = false,length=50)
	private String department;
	@Column(name="student_email",nullable = false,length=50,unique = true)
	private String email;
	@Column(name="student_contactno",nullable = false,length=50,unique = true)
	private String contactno;
	@Column(name="student_password",nullable = false,length=50)
	private String password;
	// Add this to the Student class
	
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
	
}
