package com.hibernate.oto;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Banking {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Account a3=new Account();
		a3.setId(101);
		a3.setName("Vikram");
		a3.setBalance(150.00);
		
//		Account a2=new Account();
//		a2.setId(102);
//		a2.setName("Abhinav");
//		a2.setBalance(149.00);
		
		Bank b=new Bank();
		b.setId(101);
		b.setName("SBI");
		b.setLocation("Manali");
		List<Account> list=new ArrayList<Account>();
//		list.add(a1);
		list.add(a3);
		b.setAccount(list);
		
		et.begin();
		em.persist(a3);
		//em.persist(a2);
		//em.persist(b);
		et.commit();
	}

}
