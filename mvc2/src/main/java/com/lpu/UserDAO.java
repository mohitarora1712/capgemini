package com.lpu;





import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class UserDAO {
	
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgre");
	
	public void saveUser(UserDetails user) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(user);
		et.commit();
		em.close();
	}
	
	public UserDetails findUser(int userId) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		UserDetails user = em.find(UserDetails.class, userId);
		
		return user;
	}
}

