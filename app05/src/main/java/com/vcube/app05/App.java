package com.vcube.app05;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        ApplicationContext context = new AnnotationConfigApplicationContext("MobileConfig");
         Mobile m=(Mobile)context.getBean("mob" , Mobile.class);
         m.show();
         
        
    }
}
