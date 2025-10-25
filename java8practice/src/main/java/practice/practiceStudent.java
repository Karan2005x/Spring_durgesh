package practice;

import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;



public class practiceStudent {
    public static void main(String[] args) {



        Predicate<Student> P = student -> student.getAge()>=20;

        Function<Student,Student> fun = stu-> {
            if(P.test(stu))
            {
                stu.setIsEligible(true);
            }
            else
            {
                stu.setIsEligible(false);
            }
            return stu;
        };

        CSVReader csv = new CSVReader();
        ArrayList<Student> students =  csv.csvReader();
        students.stream().filter(P).collect(Collectors.toList())
                .stream().map(fun).collect(Collectors.toList())
                .forEach(System.out::println);

    }


}
