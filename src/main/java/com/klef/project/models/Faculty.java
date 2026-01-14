package com.klef.project.models;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.primefaces.model.file.UploadedFile;

@Entity
@Table(name="faculty_table")
public class Faculty implements Serializable
{
	@Id
	@Column(name="fid",length = 30)
	private int id;
	@Column(name="fusername",nullable = false,length=30)
	private String username;
	@Column(name="fgender",nullable = false,length = 10)
	private String gender;
	@Column(name="fdepartment",nullable = false,length=30)
	private String department;
	@Column(name="femail",nullable = false,length=50,unique = true)
	private String email;
	@Column(name="fcontactno",nullable = false,length=20,unique = true)
	private String contactno;
	@Column(name="fpassword",nullable = false,length=20)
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
	
	
}
