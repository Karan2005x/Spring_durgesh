package sectionSixFunction;

import sectionThree.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class FunctionFindStudentGrade {
    public static void main(String[] args) {
        List<FunctionStudent> l = new ArrayList<FunctionStudent>();
        populate(l);
        Function<FunctionStudent,String> f1 = s-> {
            int marks = s.marks;
            if (marks>=80){
                return "A [Distinction}";}
            else if (marks>=60){
                return "B [Distinction]";}
            else if (marks>=50){
                return "C [Distinction]";}
            else if (marks>=36){
                return "D [Distinction]";}
            else {
                return "E [Distinction]";
            }
        };
        /*Predicate<FunctionStudent> p = s-> s.marks>=60;

        for (FunctionStudent s:l){
            if(p.test(s)){
                System.out.println("Student Name : "+s.name);
                System.out.println("Student Marks : "+s.marks);
                System.out.println("Student Grade : "+f1.apply(s));
            }
        }*/

        /*Predicate<FunctionStudent> p1 = s-> s.marks>=40&&s.marks<=60;

        for (FunctionStudent s:l){
            if(p1.test(s)){
                System.out.println("Student Name : "+s.name);
                System.out.println("Student Marks : "+s.marks);
                System.out.println("Student Grade : "+f1.apply(s));
            }
        }*/
        Predicate<FunctionStudent> p2 = s-> s.marks>=40&&s.marks<=70;

        for (FunctionStudent s:l){
            if(p2.test(s)){
                System.out.println("Student Name : "+s.name);
                System.out.println("Student Marks : "+s.marks);
                System.out.println("Student Grade : "+f1.apply(s));
            }
        }
    }

    public static void populate(List<FunctionStudent>l){
        l.add(new FunctionStudent("Sunny",100));
        l.add(new FunctionStudent("Bunny",65));
        l.add(new FunctionStudent("Chunni",45));
        l.add(new FunctionStudent("Munni",55));
        l.add(new FunctionStudent("Nanni",25));
    }
}


