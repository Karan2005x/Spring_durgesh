package com.lifecycle;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
	//	ApplicationContext context = new ClassPathXmlApplicationContext("C:\\Users\\HP\\IdeaProjects\\springcore\\src" +
	//			"\\main\\resources\\ciconfig.xml");


		ApplicationContext context = new ClassPathXmlApplicationContext("ciconfig.xml");

		Samosa s1 = (Samosa) context.getBean("s1");
		System.out.println(s1);
	}

}
