package com.hibernate.oto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchPerson {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Person person = em.find(Person.class, 10);
		System.out.println(person.getId());
		System.out.println(person.getName());
		
		Aadhar aadhar = person.getAadhar();
		System.out.println(aadhar.getId());
		System.out.println(aadhar.getLocation());

	}
}