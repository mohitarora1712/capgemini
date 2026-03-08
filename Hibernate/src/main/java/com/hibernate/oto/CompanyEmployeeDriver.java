package com.hibernate.oto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class CompanyEmployeeDriver {

		public static void main(String[] args) {
			EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
			EntityManager em = emf.createEntityManager();
			EntityTransaction et = em.getTransaction();
			
			Company company =new Company(1,"capg","Bangalore");
			Employee emp=new Employee(2,"Mohit",852147896,company);
			Employee emp2=new Employee(3,"Abhinav",896,company);
//			
//			et.begin();
//			em.persist(company);
//			em.persist(emp);
//			em.persist(emp2);
//			et.commit();
			
			Employee e=em.find(Employee.class,2);
			System.out.println(e.getId());
			System.out.println(e.getName());
			System.out.println(e.getSal());
			
		}
}
