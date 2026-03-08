package com.tech.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.tech.dao.DepartmentDao;
import com.tech.entity.Department;
import com.tech.entity.Student;

@Component
public class DepartmentServices {
	@Autowired
	private DepartmentDao dao;
	public Department addDepartment(String name) {
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Department name invalid");
		}
		Department dept = new Department();
		dept.setName(name);
		return dao.saveDepartment(dept);
	}
	public Department getDepartment(int id) {
		Department dept = dao.findDepartmentById(id);
		if (dept == null) {
			throw new IllegalArgumentException("Department not found");
		}
		return dept;
	}
	public void updateDepartmentName(int id, String newName) {
		getDepartment(id);
		dao.updateDepartmentName(id, newName);
	}
	public void deleteDepartment(int id) {
		getDepartment(id);
		dao.deleteDepartment(id);

	}

}
