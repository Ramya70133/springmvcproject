package app01;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Teststudent {

	public static  void main(String[] args) {
		
ApplicationContext context = new ClassPathXmlApplicationContext("/beans.xml");
    Student std=(Student)context.getBean("std");

    System.out.println(std.getSid());
    System.out.println(std.getSname());
	}

}
