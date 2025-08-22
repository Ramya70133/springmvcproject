package com.vcube.app04;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        ApplicationContext context= new ClassPathXmlApplicationContext("/beans.xml");
         Employee emp=(Employee)context.getBean("emp",Employee.class);
          emp.show();
          
          System.out.println(emp);
          
          Employee emp1=(Employee)context.getBean("emp1", Employee.class);
          emp1.show();
          
          System.out.println(emp1);
          
          Employee emp2 = (Employee)context.getBean("emp2");
          emp2.show();
          
          System.out.println(emp2);
          
          System.out.println(emp1==emp2);
    }
}