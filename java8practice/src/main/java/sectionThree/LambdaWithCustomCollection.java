package sectionThree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LambdaWithCustomCollection {

    public static void main(String[] args) {
        List<Student> students = new ArrayList<Student>();

        students.add(new Student("Ian", 23, "4"));
        students.add(new Student("Julia", 18, "9"));
        students.add(new Student("Kevin", 20, "12"));
        students.add(new Student("Laura", 21, "4"));
        students.add(new Student("Alice", 20, "2"));
        students.add(new Student("Bob", 21, "14"));
        students.add(new Student("Fiona", 20, "15"));
        students.add(new Student("George", 21, "20"));
        students.add(new Student("Hannah", 22, "11"));
        students.add(new Student("Charlie", 22, "1"));
        students.add(new Student("Diana", 23, "5"));
        students.add(new Student("Ethan", 19, "4"));


     //   Collections.sort(students,new MyComparatorStudentAllType.CompareByLevelDescending());

     //   Collections.sort(students,(obj1,obj2)->obj2.getAge()-obj1.getAge());

      //  Collections.sort(students,(obj1,obj2)->obj2.getAge()-obj1.getAge());

        Collections.sort(students,(obj1,obj2)->obj1.getLevel().compareTo(obj2.getLevel()));

        System.out.println(students);

    }
}
