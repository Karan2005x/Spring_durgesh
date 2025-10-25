package sectionThree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MyComparatorLambdaTest {
    public static void main(String[] args) {

        List<Student> studentList = new ArrayList<Student>();
        studentList.add(new Student("Suresh", 99, "A"));
        studentList.add(new Student("Rina", 34, "B"));
        studentList.add(new Student("Amit", 10, "A"));
        studentList.add(new Student("Divya", 88, "C"));
        studentList.add(new Student("Manoj", 75, "B"));
        studentList.add(new Student("Priya", 20, "A"));

        Collections.sort(studentList,  (student1, student2) ->
                (student1.getAge() > student2.getAge()) ? 1 : (student1.getAge() < student2.getAge()) ? -1 : 0);

        System.out.println(studentList);
    }
}
