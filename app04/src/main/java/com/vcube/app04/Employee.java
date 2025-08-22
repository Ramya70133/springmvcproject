package com.vcube.app04;

public class Employee {
	 int empid;
	 String empname;
	 int age;
	 
	 
	public Employee(){
		 System.out.println("no arg constructor called");
	 }
	 
   public  Employee(int empid, String empname,  int age){
    	System.out.println("3-paramaterized constructor called");
    	this.empid=empid;
    	this.empname=empname;
    	this.age=age;
    }
    
   public  Employee(String empname, int age){
    	System.out.println("2-parameterized constructors called");
    	this.empname=empname;
    	this.age= age;
    }
   
   public Employee(int age) {
	   System.out.println("1- parameterized constructors called");
	   this.age=age;
   }
    
    void show() {
    	
    	System.out.println("*******************************");
    	System.out.println("emp id:"+empid);
    	System.out.println("emp name:"+empname);
    	System.out.println("emp age:"+age);
    }
}
