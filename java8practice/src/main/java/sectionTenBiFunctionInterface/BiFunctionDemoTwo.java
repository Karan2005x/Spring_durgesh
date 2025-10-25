package sectionTenBiFunctionInterface;

import java.util.function.BiFunction;

public class BiFunctionDemoTwo {
    public static void main(String[] args) {
        BiFunction<Employee,TimeSheet,Double> f = (e,t) -> e.dailyWages* t.days;
        Employee emp = new Employee(101,"Durga",1500.0);
        TimeSheet time = new TimeSheet(101,25);

        System.out.println("Employee monthly salary " + f.apply(emp,time));
    }
}
