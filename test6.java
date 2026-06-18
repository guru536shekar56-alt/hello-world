package com.basics;

public class test6 {

		
	void method1() {
		System.out.println("method 1 printed");
		
		
	}
	void method2() {
		System.out.println("method2 printed");
		
	}
	void method3() {
		System.out.println("method3 printed");
		
	}
	static void method4() {
		System.out.println("method4 printed");
		
	}
	static void method5() {
		System.out.println("method5 printed");
		
	}
	static void method6() {
		System.out.println("method6 printed");
		
	}
	
	
	public static void main(String[] args) {
		
		test6.method6();
		test6.method5();
		test6.method4();
		
		
		System.out.println("---instance methods---");
		test6 t1 = new test6();
		t1.method1();
		test6 t2 = new test6();
		t2.method2();
		test6 t3 = new test6();
		t3.method3();
	}

}
