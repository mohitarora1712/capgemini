package com.tech.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.tech.entity.Department;
import com.tech.entity.Student;

@Component
public class StudentDao {
	@Autowired
	private EntityManagerFactory emf;

	public Student saveStudent(Student s) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(s);
		et.commit();
		em.close();
		return s;
	}

	public Student findStudentById(int id) {
		EntityManager em = emf.createEntityManager();
		Student s = em.find(Student.class, id);
		em.close();
		return s;
	}

	public void deleteStudent(int id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		Student s = em.find(Student.class, id);
		et.begin();
		if (s != null) {
			em.remove(s);
		}
		et.commit();
		em.close();
	}

	public void updateStudent(int id, String name, String email) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Student s = em.find(Student.class, id);
		if (s != null) {
			s.setName(name);
			s.setEmail(email);
		}
		et.commit();
		em.close();
	}

	public void assignStudentToDepartment(int studentId, int deptId) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Student student = em.find(Student.class, studentId);
		Department dept = em.find(Department.class, deptId);
		if (student == null || dept == null) {
			et.rollback();
			em.close();
			throw new RuntimeException("Student or Department Not Found");
		}
		student.setDepartment(dept);
		dept.getStudents().add(student);
		et.commit();
		em.close();
	}

}
