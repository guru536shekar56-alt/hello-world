package com.basics;

public class Demo2 {

	@Override
	protected void finalize()  {
		System.out.println("finalised called method");
		
	}
	void method() {
		Demo2 d5 = new Demo2();
	}
	public static void main(String[] args) {
		

		Demo2 d1 = new Demo2();
		Demo2 d2 = new Demo2();
		Demo2 d3 = new Demo2();
		new Demo2();
		d1=null;
		d2=d3;
		d3.method();
		System.gc();
	}

}
