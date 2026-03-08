package com.annot;

import java.io.Serializable;

import javax.persistence.Embeddable;

@Embeddable
public class StudentId implements Serializable{
	
	
	private long phone;
	private String email;

	public StudentId() {
		// TODO Auto-generated constructor stub
	}
	public StudentId(long phone, String email) {
		super();
		this.phone = phone;
		this.email = email;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
}
