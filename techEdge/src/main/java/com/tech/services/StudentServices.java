package com.tech.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.tech.dao.StudentDao;
import com.tech.entity.Student;

@Component
public class StudentServices {
	@Autowired
	private StudentDao dao;

	public Student registerStudent(String name, String email) {
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Invalid Name");
		}
		if (email == null || !email.contains("@")) {
			throw new IllegalArgumentException("Invalid Email");
		}
		Student s = new Student();
		s.setName(name);
		s.setEmail(email);
		return dao.saveStudent(s);
	}

	public Student getStudent(int id) {
		Student s = dao.findStudentById(id);
		if (s == null) {
			throw new IllegalArgumentException("Student not found");
		}
		return s;
	}

	public void assignStudentToDepartment(int studentId, int deptId) {
		getStudent(studentId);
		dao.assignStudentToDepartment(studentId, deptId);
	}

	public void updateStudent(int id, String name, String email) {
		getStudent(id);
		dao.updateStudent(id, name, email);
	}

	public void deleteStudent(int id) {
		getStudent(id);
		dao.deleteStudent(id);
	}

}
