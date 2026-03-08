package com.lpu.dao;

import com.lpu.entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class EmployeeDao {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	
	public Employee saveEmployee(Employee e) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et= em.getTransaction();
		
		et.begin();
		em.persist(e);
		et.commit();
		return e;
	}
	
	public Employee fetch(int id) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et= em.getTransaction();
		
		Employee e=em.find(Employee.class, id);
		return e;
	}
	
	public void update(int id, String name) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et= em.getTransaction();
		
		Employee e=em.find(Employee.class, id);
		
		et.begin();
		e.setName(name);
		em.merge(e);
		et.commit();
		
		
	}
	
	public Employee delete(int id) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et= em.getTransaction();
		Employee e=em.find(Employee.class, id);
		et.begin();
		em.remove(e);
		et.commit();
		return e;
		
	}

}
