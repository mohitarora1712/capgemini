package com.tech.main;

import javax.persistence.EntityManagerFactory;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.tech.entity.Department;
import com.tech.entity.Student;
import com.tech.services.DepartmentServices;
import com.tech.services.StudentServices;

public class Main {

 public static void main(String[] args) {


  AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(MyConfig.class);
  
  EntityManagerFactory emf=ctx.getBean(EntityManagerFactory.class);
  System.out.println(emf);


//  DepartmentServices deptService = ctx.getBean(DepartmentServices.class);
//  StudentServices studentService = ctx.getBean(StudentServices.class);
//  System.out.println("First Fetch");
//  Department d1 = deptService.getDepartment(1);
//  System.out.println(d1.getName());
//
//
//  System.out.println("Second Fetch");
//  Department d2 = deptService.getDepartment(1);
//  System.out.println(d2.getName());



//  Department cse =
//  deptService.addDepartment("Computer Science");
//
//  Department mech =
//  deptService.addDepartment("Mechanical");
//
//  System.out.println("Departments Added");



//  Student s1 =
//  studentService.registerStudent(
//  "Mohit","m@gmail.com");
//
//  Student s2 =
//  studentService.registerStudent(
//  "Rahul","r@gmail.com");
//
//  System.out.println("Students Registered");



//  studentService.assignStudentToDepartment(
//  s1.getId(),cse.getId());
//
//  studentService.assignStudentToDepartment(
//  s2.getId(),cse.getId());
//
//  System.out.println("Students Assigned");



//  studentService.updateStudent(
//  s1.getId(),
//  "Mohit Arora",
//  "new@gmail.com");
//
//  deptService.updateDepartmentName(
//  cse.getId(),
//  "CSE");



//  studentService.deleteStudent(
//  s2.getId());
//
//  deptService.deleteDepartment(
//  mech.getId());


//  ctx.close();

 }

}