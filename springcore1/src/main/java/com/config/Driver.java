package com.config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext ac = new AnnotationConfigApplicationContext(MyConfig.class);
//		Student s=ac.getBean("myStudent",Student.class);
//		Vehicle v=s.getV();
//		v.start();
//		Fruit f=s.getF();
//		f.eat();

//		Student s1=ac.getBean("student",Student.class);
//		Student s2=ac.getBean("student",Student.class);
//		Student s3=ac.getBean("student",Student.class);
//		System.out.println(s1);
//		System.out.println(s2);
//		System.out.println(s3);

		// Singleton s=ac.getBean("singleton",Singleton.class);
		Singleton.getS();
		Singleton s1 = Singleton.getS();
		Singleton s2 = Singleton.getS();
//
		System.out.println(s1 == s2);
		// System.out.println(Singleton.getS());
//		

	}

}
