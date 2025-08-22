package springapp01;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestEmployee {

	public static void main(String[] args) {
	
		ApplicationContext context = new ClassPathXmlApplicationContext("/beans.xml");
		Employee emp=(Employee) context.getBean("emp");
		System.out.println(emp.getEid());
		System.out.println(emp.getEname());
		
     
     
	}

}
