package sectionSortingExtra;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SoringTest {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Alice", 22),
                new Student("Bob", 20),
                new Student("Charlie", 25)
        );

        Collections.sort(students);

        for (Student s : students) {
            System.out.println(s);
        }

        List<Integer> num = Arrays.asList(20,25,100,124,130,135,1,0,-100);
        Collections.sort(num);
        System.out.println(num);

    }
}
