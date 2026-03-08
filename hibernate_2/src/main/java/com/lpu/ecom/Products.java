package com.lpu.ecom;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class Products {
	
	@Id
	private int productID;
	private String productName;

	@ManyToMany
	private List<Orders> orderID;
	
	@ManyToOne
	private Categories categoryID;

	public int getProductID() {
		return productID;
	}

	public void setProductID(int productID) {
		this.productID = productID;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Categories getCategoryID() {
		return categoryID;
	}

	public void setCategoryID(Categories categoryID) {
		this.categoryID = categoryID;
	}

	public List<Orders> getOrderID() {
		return orderID;
	}

	public void setOrderID(List<Orders> orderID) {
		this.orderID = orderID;
	}


	
	public Products() {
		// TODO Auto-generated constructor stub
	}
	
	
}
