package com.vcube.app03;

public class Employee {

	int empid;
	String empname;
	int age;
	
	
	Employee(){
		System.out.println(" no arg constructor called");
		
	}
	
	Employee(int empid, String empname, int age){
		
		System.out.println("3- parameterized constructor called");
		this.empid=empid;
		this.empname=empname;
		this.age=age;
	}
	
	
	Employee( String empname, int age){
		
		System.out.println(" 2-parameterized constructor called");
		this.empname=empname;
		this.age=age;
	}
	
	
	void show() {
		
		System.out.println("***************************");
		System.out.println("emp id: " +empid);
		System.out.println("emp   Name: " +empname);
		System.out.println("emp  age: " +age);
	}
}
