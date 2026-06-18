package com.basics;

public class test1 {
	
	static test1 t1 = new test1();
	public static void method1() {
		System.out.println("method1 called");
		method2();
		
	}
	public static void method2() {
		System.out.println("method2 called");
		method3();
		
	}
	public static void method3() {
		System.out.println("method3 called");
		t1.method4();
		
		
	}
	 void method4() {
		System.out.println("method4 called");
		method5();
		
	}
	 void method5() {
		 System.out.println("method5 called");
		 method6();
	 }
	 void method6() {
		 System.out.println("method6 called");
		 
	 }
	public static void main(String[] args) {
		test1.method1();
		
		
	}

}

