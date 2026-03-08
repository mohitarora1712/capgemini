package com.hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class SaveStudent {
	public static void main(String[] args) {
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
		EntityManager em= emf.createEntityManager();//Create Methods
		EntityTransaction et=em.getTransaction();//DML   (HANDLE TRANSACTION)
		
		Student s1= new Student();
		s1.setStudentId(1);
		s1.setName("Abhinav");
		s1.setPhone(789632145);
		
		Student s2= new Student();
		s2.setStudentId(2);
		s2.setName("Nityam");
		s2.setPhone(963214785);
		
		Student s3= new Student();
		s3.setStudentId(3);
		s3.setName("Vikram");
		s3.setPhone(785236984);
		
		
		et.begin();
		em.persist(s1);//Method call
		em.persist(s2);
		em.persist(s3);
		et.commit();
		
		
	}
}
