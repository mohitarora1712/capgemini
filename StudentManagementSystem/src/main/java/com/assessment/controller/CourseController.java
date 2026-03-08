package com.assessment.controller;

import com.assessment.entity.Course;
import com.assessment.service.CourseService;

public class CourseController {

    private static CourseService service = new CourseService();

    public static void main(String[] args) {

        // create courses
        service.createCourse("Java","Ravi");
        service.createCourse("Spring Boot","Sandeep");
        service.createCourse("Hibernate","xyz");

        // fetch course
        Course c = service.getCourse(1);
        System.out.println("Course Name: " + c.getCourseName());
    }
}
