package sectionEightConsumer;


import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;


public class ConsumerStudentInfo {
    public static void main(String[] args) {
        ArrayList<Student> l = new ArrayList<Student>();
        populate(l);
        Predicate<Student> p = s->s.marks>=60;

        Function<Student,String> f = s-> {
            int marks = s.marks;
            if(marks>=80){return "A [Distinction]";}
            else if(marks>=60){return "B [Distinction]";}
            else if(marks>=50){return "C [Distinction]";}
            else if(marks>=36){return "D [Distinction]";}
            else {return "Failed";}
        };

        Consumer<Student> con = s->{
            System.out.println("Student Name : " + s.name);
            System.out.println("Student Marks : " + s.marks);
            System.out.println("Student Grade : " + f.apply(s));
        };
        for (Student stu:l){
            if(p.test(stu)){
                con.accept(stu);
            }
        }

    }
    public static void populate(ArrayList<Student> list){
        list.add(new Student("Sunny",100));
        list.add(new Student("Bunny",65));
        list.add(new Student("Hunny",55));
        list.add(new Student("Chunny",45));
        list.add(new Student("Pinni",25));
    }
}




