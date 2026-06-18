package com.basics;

public class test5 {

	static {
		System.out.println("static1 block executed");
		
	}
	
	{
		System.out.println("instance block executed");
		
	}
	public test5() {
		System.out.println("constructor executed");
	}
	public static void main(String[] args) {

		System.out.println("inside main method");
		
		System.out.println("creating first object");
		test5 t5 = new test5();
		 
		System.out.println("creating second object");
		test5 t6 = new test5();
	}

}
