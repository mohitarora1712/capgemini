package com.hibernate.oto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity 
public class Company {
	
	@Id
	private int id;
	private String name;
	private String location;
	
	
	public Company(int id, String name, String location) {
		super();
		this.id = id;
		this.name = name;
		this.location = location;
	}
	
	
}
