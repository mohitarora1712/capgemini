package com.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component /*(value = "myStudent")*/
@Scope(value = "prototype")
public class Student {
	@Autowired
	@Qualifier(value="car")
	Vehicle v;//car bike
	@Autowired
	Fruit f;
	
	
	
	 public Fruit getF() {
		return f;
	}

	public void setF(Fruit f) {
		this.f = f;
	}

	 public Vehicle getV() {
		return v;
	}

	public void setV(Vehicle v) {
		this.v = v;
	}
	

	 public void study() {
		// TODO Auto-generated method stub
		System.out.println("Sleeping");

	}
}
