package com.spring.orm;

import com.spring.orm.dao.StudentDao;
import com.spring.orm.entities.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        StudentDao studentDao = context.getBean("studentDao", StudentDao.class);
//        Student student = new Student(2325,"Udaipur","Rajeev");
//        int r = studentDao.insert(student);
//        System.out.println("done : " + r);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        boolean go=true;
        while (go){
            System.out.println("Press 1 to add new student");
            System.out.println("Press 2 to display all student");
            System.out.println("Press 3 to get details of single students");
            System.out.println("Press 4 to delete student");
            System.out.println("Press 5 to update student");
            System.out.println("Press 6 to exit");

            try {

                int input = Integer.parseInt(br.readLine());

//                if (input==1){
//                    //add a new student
//                } else if (input==2) {
//                    //display student
//                }
                switch (input){
                    case 1:
                        //add  a new student
                        //taking input from the user
                        System.out.println("Enter user id : ");
                        int uId = Integer.parseInt(br.readLine());

                        System.out.println("Enter user name : ");
                        String uName = br.readLine();

                        System.out.println("Enter user city : ");
                        String uCity = br.readLine();
                        //creating student object and setting values
                        Student s = new Student();
                        s.setStudentId(uId);
                        s.setStudentName(uName);
                        s.setStudentCity(uCity);
                        //saving student object to database by calling insert of student Dao
                        int r = studentDao.insert(s);
                        System.out.println(r + " : Student Added");
                        System.out.println("************************************************");

                        break;
                    case 2:
                        //display all student
                        System.out.println("************************************************");
                        List<Student> allStudents = studentDao.getAllStudents();
                        for(Student st:allStudents){
                            System.out.println("Id : " + st.getStudentId());
                            System.out.println("Name : " + st.getStudentName());
                            System.out.println("City : " + st.getStudentCity());
                            System.out.println("_________________________________________________");
                        }
                        System.out.println("************************************************");
                        break;
                    case 3:
                        //get single student
                        System.out.println("Enter user id : ");
                        int userId = Integer.parseInt(br.readLine());
                        Student student = studentDao.getStudent(userId);
                        System.out.println("Id : " + student.getStudentId());
                        System.out.println("Name : " + student.getStudentName());
                        System.out.println("City : " + student.getStudentCity());
                        System.out.println("_________________________________________________");
                        break;
                    case 4:
                        //delete student
                        System.out.println("Enter user id : ");
                        int id = Integer.parseInt(br.readLine());
                        studentDao.deleteStudent(id);
                        System.out.println(id + " student deleted");
                        break;
                    case 5:
                        //update student6
                        break;
                    case 6:
                        //exit
                        go=false;
                        break;
                }

            } catch (Exception e) {
                System.out.println("Invalid Input try with another one");
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Thank you for using my application");


    }
}
