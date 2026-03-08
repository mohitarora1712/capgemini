package com.hibernate.oto;

import java.util.List;

import com.hibernate.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Driver {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
//		Query query = em.createQuery("select s from Student s");
//		List<Student> students = query.getResultList();
//		for(Student s:students) {
//			System.out.println(s.getStudentId());
//			System.out.println(s.getName());
//			System.out.println(s.getPhone());
//			System.out.println("--------------");
//		}
		
//		Aadhar a = new Aadhar();
//		a.setId(101);
//		a.setLocation("china");
//		
//		Person p = new Person();
//		p.setId(10);
//		p.setName("raju");
//		p.setAadhar(a);
//		
//		Aadhar s=em.find(Aadhar.class, 2);//Fetch Student from db with is
//		s.setLocation("India");//Assign new Value
//		
//		et.begin();
//		em.merge(s);//Call Update
//		et.commit();
//		
//		
//		et.begin();
//		em.persist(p);
//		em.persist(a);
//		et.commit();
//		
	}
}