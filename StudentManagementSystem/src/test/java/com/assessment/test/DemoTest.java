package com.assessment.test;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class DemoTest {
	
	@Test
	public void demo1() {
		Assertions.assertEquals("xyz", "xyx");
	}
	@Test
	public void demo2() {
		Assertions.assertNotNull(null, "null value is not allowed");
	}
	@Test
	public void demo3() {
		Assertions.assertThrows(ArithmeticException.class, ()->{
			int res=7/0;
		});
	}
	@Test
	public void demo4() {
		Assertions.assertDoesNotThrow(()->{
			int res=7/0;
		});
	}
	@Test
	public void demo5() {
		String s1="xyz";
		String s2="xyz";
		Assertions.assertSame(s1,s2);
	}
	@Test
	public void demo6() {
		int age=17;
		if(age<17) {
		fail("Age is less than 18");
		}
	}
	@Test
	public void demo7() {
		int[] arr1= {10,20,30};
		int[] arr2= {10,20,30};
		Assertions.assertArrayEquals(arr1, arr2);
	}
	@Test
	public void demo8() {
		boolean res=true;
		Assertions.assertFalse(res);
	}
	
	@ParameterizedTest
	@CsvSource({"2,3,5", "10,20,40", "-1,1,9"})
	void testAddition(int a, int b, int expected) {
		int res=a+b;
		Assertions.assertEquals(expected, res);
	}

}
