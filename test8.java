package com.basics;

public class test8 {
//	test8 t2 = new test8();

	static void method1() {
		System.out.println("method1 started");
		method2();
		
	}
	
	static void method2() {
		System.out.println("method2 started");
	
		test8 t2 = new test8();
		t2.method3();
		
	}
	
	void method3() {
		System.out.println("method3 started");
		method4();
		
	}
	void method4() {
		System.out.println("method4 started");
	}
		
	public static void main(String[] args) {
		
		test8 t1 = new test8();

		t1.method1();

	}

}
