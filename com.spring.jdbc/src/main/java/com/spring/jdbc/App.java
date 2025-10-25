package com.spring.jdbc;

import com.spring.jdbc.dao.StudentDao;
import com.spring.jdbc.entities.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


import java.util.List;


public class App {
    public static void main(String[] args) {
        System.out.println("My Program is Started......");
        ApplicationContext context = new AnnotationConfigApplicationContext(JdbcConfig.class);

        StudentDao studentDao = context.getBean("studentDao", StudentDao.class);
// Insert =>
//        Student student = new Student();
//        student.setId(111);
//        student.setName("Nirma");
//        student.setCity("Jodhpur");
//
//        int result = studentDao.insert(student);
//
//        System.out.println("Student added : "+ result);
// Update =>
//        Student student = new Student();
//        student.setId(11);
//        student.setName("Raj Kumar");
//        student.setCity("Jaipur");
//        int result = studentDao.change(student);
//        System.out.println("data changed : " + result);
// Delete =>
//          int result = studentDao.delete(234);
//          System.out.println("deleted : " + result);

//            Student student = studentDao.getStudent(111);
//            System.out.println(student);
            List<Student> students = studentDao.getAllStudents();
            for(Student s:students){
                System.out.println(s);
            }




    }
}