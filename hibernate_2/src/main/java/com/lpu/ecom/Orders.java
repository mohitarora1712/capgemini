package com.lpu.ecom;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class Orders {
	@Id
	private int order_ID;
	private String order_name;
	
	@ManyToOne
	private Delivery delivery_id;
	
	@ManyToOne
	private Customer customer_id;
	
	@ManyToMany
	private List<Products> productID;

	public int getOrder_ID() {
		return order_ID;
	}

	public void setOrder_ID(int order_ID) {
		this.order_ID = order_ID;
	}

	public String getOrder_name() {
		return order_name;
	}

	public void setOrder_name(String order_name) {
		this.order_name = order_name;
	}

	public Delivery getDelivery_id() {
		return delivery_id;
	}

	public void setDelivery_id(Delivery delivery_id) {
		this.delivery_id = delivery_id;
	}

	public Customer getCustomer_id() {
		return customer_id;
	}

	public void setCustomer_id(Customer customer_id) {
		this.customer_id = customer_id;
	}
	
	public Orders() {
		// TODO Auto-generated constructor stub
	}
}
