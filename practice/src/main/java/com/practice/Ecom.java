package com.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.*;


public class Ecom {
	public static void main(String[] args) {
		Order o1=new Order("A1","Mohit","Food",1500,"Saharanpur","PAID");
		Order o2=new Order("A2","Nityam","Clothes",3000,"Katua","NOT PAID");
		Order o3=new Order("A3","Abhinav","Beauty",9000,"Jaunpur","PAID");
		Order o4=new Order("A4","Vikram","Asla",15000,"Koi Nhi Janta","NOT PAID");
		
		List<Order> list=Arrays.asList(o1,o2,o4,o4);
		
		BasicBusinessQueries b=new BasicBusinessQueries();
		b.allPaidOrders(list);
		
		
	}

}
class Order{
	private String orderId;
	private String customerName;
	private String category;
	private int amount;
	private String city;
	private String status;
	
	

	public Order(String orderId, String customerName, String category, int amount, String city, String status) {
		super();
		this.orderId = orderId;
		this.customerName = customerName;
		this.category = category;
		this.amount = amount;
		this.city = city;
		this.status = status;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	public String toString() {
		return "Order Id: "+orderId+" Name: "+customerName+" Category: "+category;
	}
	
}

class BasicBusinessQueries{
	public List<Order>  allPaidOrders(List<Order> list) {
		return list.stream().filter(x->x.getStatus().equals("PAID")).collect(Collectors.toList());	
	}
	public int totalOrder(List<Order> list) {
		return (int)list.stream().count();
	}
	public int totalRevenue(List<Order> list) {
		return list.stream().filter(x->x.getStatus().equals("PAID")).map(x->x.getAmount()).reduce(0,Integer::sum);
	}
	public Order highestOrder(List<Order> list) {
		return list.stream().max(Comparator.comparing(Order::getAmount)).get();
	}
	public Order lowestOrder(List<Order> list) {
		return list.stream().min(Comparator.comparing(Order::getAmount)).get();
	}
	
	
}
