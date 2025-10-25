package sectionTenBiFunctionInterface;

import java.util.ArrayList;
import java.util.function.BiFunction;

public class BiFunctionDemo {
    public static void main(String[] args) {
        ArrayList<Student> l = new ArrayList<Student>();
        BiFunction<String,Integer,Student> f = (name ,rollNo) -> new Student(name,rollNo);
        l.add(f.apply("Durga",100));
        l.add(f.apply("Omy",300));
        l.add(f.apply("Shiva",300));
        l.add(f.apply("Pawan",400));

        for (Student stu : l){
            System.out.println("Student Name : " + stu.name);
            System.out.println("Student Marks : " + stu.rollNo);
        }
    }

}
