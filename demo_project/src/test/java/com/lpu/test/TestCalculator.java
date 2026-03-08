package com.lpu.test;
import org.junit.jupiter.api.*;
import com.lpu.Calculator;
public class TestCalculator {
	static Calculator c=null;
	public static void Object() {
		System.out.println("object create");
		c=new Calculator();
	}
	@Test
	public void testAdd() {
		
		int res=c.add(3,4);
		
		Assertions.assertEquals(7,  res);
	}
	@Test
	public void testSub() {
		
		int sub=c.sub(5,3);
		Assertions.assertEquals(2, sub);
	}
}
