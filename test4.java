package com.basics;

public class test4 {
	
	{
		System.out.println("instance block-2 calling");
	
	}
	public static void main(String[] args) {

		System.out.println("main method started");
		
	}
	static {
		System.out.println("static block-2 called");
	}

	static {
		System.out.println("static block-3 called");
	}
}
