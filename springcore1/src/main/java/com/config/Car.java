package com.config;

import org.springframework.stereotype.Component;

@Component
public class Car implements Vehicle{
	public void start() {
		System.out.println("Car Started");
	}
}
