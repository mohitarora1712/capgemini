package com.assessment.controller;

import com.assessment.dao.CourseDao;
import com.assessment.entity.Course;
import com.assessment.entity.Student;
import com.assessment.service.StudentService;

public class StudentController {

	public static void main(String[] args) {

	    StudentService studentService = new StudentService();
	    CourseDao courseDao = new CourseDao();

	    // create students
	    Student s1 = studentService.registerStudent("Abhinav", 21, 82);
	    Student s2 = studentService.registerStudent("Nityam", 22, 75);
	    Student s3 = studentService.registerStudent("Akram", 20, 88);

	    // create courses with trainer
	    Course c1 = courseDao.saveCourse(new Course("Java", "Ravi"));
	    Course c2 = courseDao.saveCourse(new Course("Hibernate", "Sandeep"));
	    Course c3 = courseDao.saveCourse(new Course("Spring", "xyz"));

	    // assign courses
	    studentService.assignCourseToStudent(s1.getId(), c1.getId());
	    studentService.assignCourseToStudent(s1.getId(), c2.getId());

	    studentService.assignCourseToStudent(s2.getId(), c1.getId());
	    studentService.assignCourseToStudent(s2.getId(), c3.getId());

	    studentService.assignCourseToStudent(s3.getId(), c2.getId());

	    System.out.println("Data inserted successfully");
	}

}
