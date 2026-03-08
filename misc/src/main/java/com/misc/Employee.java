package com.misc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {
	private int id;
	private String name;
	private double sal;
	public int getId() {
		return id;
	}
	@Value("101")
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	@Value("Mohit")
	public void setName(String name) {
		this.name = name;
	}
	public double getSal() {
		return sal;
	}
	@Value("100000000")
	public void setSal(double sal) {
		this.sal = sal;
	}
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}
}
