package com.annot;

import java.util.Arrays;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.annot.MyConfig;

public class Driver {
	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext context= new AnnotationConfigApplicationContext(MyConfig.class);
		BeanLifeCycle bean= context.getBean(BeanLifeCycle.class);
		bean.useBean();
		context.close();
		
//		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
//		EntityManager em=emf.createEntityManager();
//		EntityTransaction et= em.getTransaction();
//		
//		Student s= new Student();
//		s.setStudent(new StudentId(888,"xyz"));
//		s.setAge(19);
//		s.setName("Raju");
//		s.setSubjects(Arrays.asList("java","sql"));
//		
//		Address address1=new Address();
//		address1.setCity("Hyderabad");
//		address1.setPincode("247452");
//		address1.setHouseNumber(123);
//		s.setAddress(address1);
//		
//		Student s2=new Student();
//		s2.setStudent(new StudentId(888,"abc"));
//		s2.setAge(20);
//		s2.setName("Mohan");
//		s2.setSubjects(Arrays.asList("cpp","mern"));
//		s2.setAddress(address1);
//		
//		et.begin();
//		em.persist(s);
//		em.persist(s2);
//		et.commit();
		
		
	}

}
