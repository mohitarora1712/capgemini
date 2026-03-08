package com.assessment.service;

import com.assessment.dao.StudentDao;
import com.assessment.entity.Student;

public class StudentService {

    private StudentDao dao = new StudentDao();

    public Student registerStudent(String name, int age, double marks) {

        if (age < 18 || age > 100)
            throw new IllegalArgumentException("Invalid age");

        if (marks < 0 || marks > 100)
            throw new IllegalArgumentException("Invalid marks");

        Student s = new Student(name, age, marks);
        return dao.saveStudent(s);
    }

    public Student getStudent(int id) {
        Student s = dao.findStudentById(id);
        if (s == null)
            throw new IllegalArgumentException("Student not found");
        return s;
    }

    // 🔥 delegate relationship handling to DAO
    public void assignCourseToStudent(int studentId, int courseId) {
        dao.assignCourseToStudent(studentId, courseId);
    }

    public void deleteStudent(int id) {
        getStudent(id);
        dao.deleteById(id);
    }
}
