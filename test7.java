package com.basics;

public class test7 {
	test7 t1 = new test7();
	
	static void method1() {
		System.out.println("method1 started");
		method2();
		
	}
	
	static void method2() {
		System.out.println("method2 started");
		method3();
		
	}
	
	void method3() {
		System.out.println("method3 started");
		method4();
		
	}
	void method4() {
		System.out.println("method4 started");
		method1();
		
	}
	public static void main(String[] args) {
		
	}

}
