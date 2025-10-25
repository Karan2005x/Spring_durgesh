package testprograms;

import sectionThree.Student;

import java.util.function.BiPredicate;

public class BiFunctionTest {

    public static void main(String[] args) {

        BiPredicate<Integer,Integer> p = (a,b) -> (a + b) % 2 == 0;
        //System.out.println(p.test(10,30));

        BiPredicate<Student,Student> P = (student, student2) -> student.equals(student2);

        Student student = new Student("Karan", 21, "MCA");
        Student student2 = new Student("Karan", 21, "BCA");

        System.out.println(P.test(student,student2));

    }
}
