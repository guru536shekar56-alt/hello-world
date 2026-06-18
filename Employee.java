package com.basics;

public class Employee {

	int empId;
	String empName;
	int empsalary;
	String empDept;

	public static void main(String[] args) {

		Employee e1 = new Employee();
		e1.empId = 1;
		e1.empName = "shekar";
		e1.empsalary = 300000;
		e1.empDept = "analyst";
		System.out.println("emplyee id:" + e1.empId);
		System.out.println("emplyee name: " + e1.empName);
		System.out.println("empliyee salary: " + e1.empsalary);
		System.out.println("emplyee dept : " + e1.empDept);

		Employee e2 = new Employee();
		e2.empId = 2;
		e2.empName = "bharat";
		e2.empsalary = 200000;
		e2.empDept = "testing";
		System.out.println("emplyee id:" + e2.empId);
		System.out.println("emplyee name: " + e2.empName);
		System.out.println("empliyee salary: " + e2.empsalary);
		System.out.println("emplyee dept : " + e2.empDept);
	}

}
