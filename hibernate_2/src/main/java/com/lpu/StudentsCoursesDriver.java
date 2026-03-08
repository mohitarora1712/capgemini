package com.lpu;

import java.util.Arrays;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StudentsCoursesDriver {
	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		Students std = em.find(Students.class, 10);
		List<Courses> list=std.getCourses();
		for(Courses cs: list) {
			if(cs.getId()==101) {
			cs.setTrainer("Vaishnav");
			}else if(cs.getId()==102){
				cs.setTrainer("Ravi");
			}
		}
		
		et.begin();
		em.merge(std);
		et.commit();

		
		
//		Students student1 = new Students();
//		student1.setId(10);
//		student1.setName("Abhinav");
//		
//		Students student2=new Students();
//		student2.setId(11);
//		student2.setName("Nityam");
//		
//		
//		Courses course1=new Courses();
//		course1.setId(101);
//		course1.setName("SQL");
//		Courses course2=new Courses();
//		course2.setId(102);
//		course2.setName("JAVA");
//		
//		student1.setCourses(Arrays.asList(course1,course2));
//		student2.setCourses(Arrays.asList(course1,course2));
//		
//		course1.setStudents(Arrays.asList(student1,student2));
//		course2.setStudents(Arrays.asList(student1,student2));
//		
//		et.begin();
//		em.persist(student1);
//		em.persist(student2);
//		em.persist(course1);
//		em.persist(course2);
//		et.commit();

	}
}
