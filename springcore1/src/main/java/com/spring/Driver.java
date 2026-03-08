package com.spring;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		//BeanFactory b;
		ApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
		
		
		
		
		System.out.println("Main Start");
		//Student s= new Student();
		Student student=(context.getBean("myStudent",Student.class));  //IOC
		Employee e=context.getBean("myEmployee",Employee.class);//IOC
		//Laptop l=context.getBean("myLap",Laptop.class);
		College c=context.getBean("myCollege",College.class);//IOC
		student.study();
		
		System.out.println(e.getId());
		System.out.println(e.getName());
		e.getLaptop().name();
		
		

		//l.name();
		e.work();
		
		c.name();
		System.out.println("main End");
	}

}
