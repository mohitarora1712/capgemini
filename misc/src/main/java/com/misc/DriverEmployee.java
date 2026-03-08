package com.misc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.misc.MyConfig;


public class DriverEmployee {
	public static void main(String[] args) {
		ApplicationContext ac= new AnnotationConfigApplicationContext(MyConfig.class);
		Employee e=ac.getBean("employee",Employee.class);
		System.out.println(e.getId());

	}

}
