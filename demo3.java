package com.basics;

public class demo3 {

	@Override
	protected void finalize()  {
		System.out.println("finalized method printed");
		
	}
	void method() {
		demo3 d4 = new demo3();
		
	}
	
	public static void main(String[] args) {
		
		demo3 d1 = new demo3();
		demo3 d2 = new demo3();
		demo3 d3 = new demo3();
		new demo3 ();
		d1 = null;
		d2 = d3;
		d2.method();
		
		System.gc();
		
	}
		
	
}