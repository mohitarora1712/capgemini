package com.hibernate;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class StudentCrudImp implements StudentCRUD {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();

	public static void main(String[] args) {
		StudentCRUD sc = new StudentCrudImp();
		
		//   sc.saveStudent(3,"Vikram",85214789);
		// sc.updateStudentName(2,"Salgota");    UPDATE

		// sc.deleteStudentById(3);   DELETE

		// sc.findStudent(1);   FIND
		
		sc.findAllStudents();

	}

	@Override
	public void saveStudent(int id, String name, long phone) {
		// TODO Auto-generated method stub
		Student s = new Student();
		s.setStudentId(id);        
		s.setName(name);
		s.setPhone(phone);
		
		et.begin();
		em.persist(s);
		et.commit();
		System.out.println("Save");

	}

	@Override
	public void updateStudentName(int id, String name) {
		// TODO Auto-generated method stub
		Student s = em.find(Student.class, id);// Fetch Student from db with is
		s.setName(name);

		et.begin();
		em.merge(s);
		et.commit();
		System.out.println("Updated Name");

	}

	@Override
	public void deleteStudentById(int id) {
		// TODO Auto-generated method stub
		Student s = em.find(Student.class, id);// Fetch Student from db with is

		et.begin();
		em.remove(s);// Call Delete
		et.commit();
		System.out.println("Deleted");

	}

	@Override
	public void findStudent(int id) {
		// TODO Auto-generated method stub
		Student s = em.find(Student.class, id);
		System.out.println("id=" + s.getStudentId());
		System.out.println("Name=" + s.getName());
		System.out.println("Phone=" + s.getPhone());
		System.out.println("Found");
		

	}

	@Override
	public void findAllStudents() {
		// TODO Auto-generated method stub
		Query query = em.createQuery("select s from Student s");
		List<Student> students= query.getResultList();
		for(Student s: students) {
			System.out.println(s.getStudentId());
			System.out.println(s.getName());
			System.out.println(s.getPhone());
		
	}
	
	}

}
