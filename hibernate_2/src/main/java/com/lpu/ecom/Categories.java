package com.lpu.ecom;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Categories {
	@Id
	private int categoryID;
	private String categoryName;
	private String categoryType;
	
	@OneToMany
	private List<Products> productID;

	public int getCategoryID() {
		return categoryID;
	}

	public void setCategoryID(int categoryID) {
		this.categoryID = categoryID;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getCategoryType() {
		return categoryType;
	}

	public void setCategoryType(String categoryType) {
		this.categoryType = categoryType;
	}

	public List<Products> getProductID() {
		return productID;
	}

	public void setProductID(List<Products> productID) {
		this.productID = productID;
	}
	
	public Categories() {
		// TODO Auto-generated constructor stub
	}
}
