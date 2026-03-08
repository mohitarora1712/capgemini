package com.hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FindStudentById {
	public static void main(String[] args) {
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
		EntityManager em= emf.createEntityManager();
		
		Student s=em.find(Student.class, 1);
		System.out.println("id="+s.getStudentId());
		System.out.println("Name="+s.getName());
		System.out.println("Phone="+s.getPhone());
	}
}
