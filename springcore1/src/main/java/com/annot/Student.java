package com.annot;

import java.util.List;

import javax.persistence.ElementCollection;
import javax.persistence.Embedded;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

@Entity
public class Student {

	@EmbeddedId
	private StudentId student;
	private String name;
	private int age;
	
	@ElementCollection
	private List<String> subjects;
	
	@Embedded
	private Address address;
	public StudentId getStudent() {
		return student;
	}
	public void setStudent(StudentId student) {
		this.student = student;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public List<String> getSubjects() {
		return subjects;
	}
	public void setSubjects(List<String> subjects) {
		this.subjects = subjects;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
	public Student() {
		// TODO Auto-generated constructor stub
	}
	
	
	

}
