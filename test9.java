package com.basics;

public class test9 {

	@Override
	protected void finalize()  {
		
		System.out.println("finalised called method1");
		
	}
	void method2() {
		test9 t1 = new test9();
		System.out.println("method3 called by user");
		
	}
	
	public static void main(String[] args) {

		test9 t1 = new test9();
		test9 t2 = new test9();
		test9 t3 = new test9();
		test9 t4 = new test9();
		
	}

}
