package com.assessment.service;

import com.assessment.dao.CourseDao;
import com.assessment.entity.Course;

public class CourseService {

    private CourseDao dao = new CourseDao();

    public Course createCourse(String name, String trainer) {

        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        if (trainer == null || trainer.trim().isEmpty()) {
            throw new IllegalArgumentException("Trainer name cannot be empty");
        }


        Course c = new Course(name,trainer);
        return dao.saveCourse(c);
    }

    public Course getCourse(int id) {
        Course c = dao.findCourseById(id);
        if (c == null) {
            throw new IllegalArgumentException("Course not found");
        }
        return c;
    }
}
