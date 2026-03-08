package com.assessment.dao;

import javax.persistence.*;

import com.assessment.entity.Course;
import com.assessment.entity.Student;

public class StudentDao {

    private EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("dev");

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

    public void assignCourseToStudent(int studentId, int courseId) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        et.begin();

        Student student = em.find(Student.class, studentId);
        Course course = em.find(Course.class, courseId);

        if (student == null || course == null) {
            et.rollback();
            em.close();
            throw new IllegalArgumentException("Student or Course not found");
        }

        student.addCourse(course); 

        et.commit();
        em.close();
    }

    public void deleteById(int id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Student s = em.find(Student.class, id);
        et.begin();
        if (s != null) em.remove(s);
        et.commit();
        em.close();
    }
}
