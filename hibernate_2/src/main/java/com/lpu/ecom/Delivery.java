package com.lpu.ecom;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Delivery {
	@Id
	private int deliveryID;
	private String type;
	private String status;
	public int getDeliveryID() {
		return deliveryID;
	}
	public void setDeliveryID(int deliveryID) {
		this.deliveryID = deliveryID;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public Delivery() {
		// TODO Auto-generated constructor stub
	}
	
}
