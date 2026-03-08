package com.tech.main;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.tech")
public class MyConfig {
	@Bean
	public EntityManagerFactory getEMF() {
		return new Persistence().createEntityManagerFactory("dev");
	}
	

}
