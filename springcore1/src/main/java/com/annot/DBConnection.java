package com.annot;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class DBConnection {
	
	EntityManagerFactory emf;
	
	
	public DBConnection() {
		// TODO Auto-generated constructor stub
		System.out.println("Instant");
	}
	@PostConstruct
	public void init() {
		emf=Persistence.createEntityManagerFactory("dev");
		//System.out.println("Initial");
	}
	public void fetchData() {
		EntityManager em= emf.createEntityManager();
		Student s=em.find(Student.class, 888);
		System.out.println(s.getName());
		System.out.println("Phase 3");
	}
	@PreDestroy
	public void closeEMF() {
		emf.close();
		System.out.println("Destroy");
	}

}
