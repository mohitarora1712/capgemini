package com.tech.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.tech.entity.Department;

@Component
public class DepartmentDao {
	@Autowired
	private EntityManagerFactory emf;

	public Department saveDepartment(Department dept) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(dept);
		et.commit();
		em.close();
		return dept;
	}

	public Department findDepartmentById(int id) {

		EntityManager em = emf.createEntityManager();
		Department dept = em.find(Department.class, id);
		em.close();
		return dept;
	}

	public void deleteDepartment(int id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		Department dept = em.find(Department.class, id);
		et.begin();
		if (dept != null) {
			em.remove(dept);
		}
		et.commit();
		em.close();
	}

	public void updateDepartmentName(int id, String newName) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Department dept = em.find(Department.class, id);
		if (dept != null) {
			dept.setName(newName);
			em.merge(dept);
		}
		et.commit();
		em.close();
	}

}
