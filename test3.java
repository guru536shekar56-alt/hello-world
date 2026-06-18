package com.basics;

public class test3 {
	
	static int count = 0;

	{
		
		count++;
//		System.out.println(count);
		
	}
	public static void main(String[] args) {

		test3 t1 = new test3();
		test3 t2 = new test3();
		test3 t3 = new test3();
		test3 t4 = new test3();
		
		System.out.println(count);
		
		
	}

}
