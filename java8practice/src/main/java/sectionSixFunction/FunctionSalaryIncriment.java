package sectionSixFunction;

import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.Predicate;

import static sectionSixFunction.Employee.populate;

public class FunctionSalaryIncriment {
    public static void main(String[] args) {
        ArrayList<Employee> l = new ArrayList<Employee>();
        populate(l);

        System.out.println("Before increment");
        System.out.println(l);

        Predicate<Employee> p = e -> e.salary<35000;
        Function<Employee,Employee> f= e -> {
            e.salary = e.salary + 5000;
            return e;
        };

        System.out.println("After increment");

        ArrayList<Employee> l2 = new ArrayList<Employee>();
        for (Employee e:l){
            if(p.test(e)){
                l2.add(f.apply(e));
            }
        }System.out.println(l2);

        }
    }

