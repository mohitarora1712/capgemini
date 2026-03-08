package com.hibernate;

public interface StudentCRUD {
	
	void saveStudent(int id, String name, long phone);
	void updateStudentName(int id, String name);
	void deleteStudentById(int id);
	void findStudent(int id);
	void findAllStudents();
}
