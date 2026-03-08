package com.lpu.ecom;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Customer {
	@Id
	private int customer_ID;
	private String name;
	private String email;
	private String address;
	
	@OneToMany
	private List<Orders> order_ID;
	
	public List<Orders> getOrder_ID() {
		return order_ID;
	}
	public void setOrder_ID(List<Orders> order_ID) {
		this.order_ID = order_ID;
	}
	public int getCustomer_ID() {
		return customer_ID;
	}
	public void setCustomer_ID(int customer_ID) {
		this.customer_ID = customer_ID;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	public Customer() {
		// TODO Auto-generated constructor stub
	}
	
	
}
