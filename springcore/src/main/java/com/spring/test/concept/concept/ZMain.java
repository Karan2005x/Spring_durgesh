package com.spring.test.concept.concept;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springcore.springcore.Student;

public class ZMain {

	public static void main(String[] args) {
		System.out.println("Hello World!");
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		Student student1 = (Student) context.getBean("student1");
		System.out.println(student1);
		Student student2 = (Student) context.getBean("student2");
		System.out.println(student2);
		Student student3 = (Student) context.getBean("student3");
		System.out.println(student3);

	}
}