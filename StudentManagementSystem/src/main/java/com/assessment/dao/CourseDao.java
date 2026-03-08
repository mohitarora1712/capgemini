package com.assessment.dao;

import javax.persistence.*;

import com.assessment.entity.Course;

public class CourseDao {

    private EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("dev");

    public Course saveCourse(Course c) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        et.begin();
        em.persist(c);
        et.commit();
        em.close();

        return c;
    }

    public Course findCourseById(int id) {
        EntityManager em = emf.createEntityManager();
        Course c = em.find(Course.class, id);
        em.close();
        return c;
    }
}
