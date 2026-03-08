package com.annot;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class BeanLifeCycle {
	public BeanLifeCycle() {
		// TODO Auto-generated constructor stub
		System.out.println("Instant");
	}
	@PostConstruct
	public void init() {
		System.out.println("Initial");
	}
	public void useBean() {
		System.out.println("In use");
	}
	@PreDestroy
	public void destroy() {
		System.out.println("Destroy");
	}

}
