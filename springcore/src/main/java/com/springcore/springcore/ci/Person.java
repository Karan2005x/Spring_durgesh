package com.springcore.springcore.ci;

import com.springcore.springcore.Student;

public class Person {
	private String name;
	private Integer personId;
	private Student stu;
	
	
	
	
	
	public Person(String name, Integer personId, Student stu) {
		super();
		this.name = name;
		this.personId = personId;
		this.stu = stu;
	}

	public Person() {

	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", personId=" + personId + ", stu=" + stu + "]";
	}
	
	
	
	

}
