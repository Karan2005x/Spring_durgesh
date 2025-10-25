package sectionFiveDefaultMethod;

import org.w3c.dom.ls.LSOutput;

import java.util.function.Predicate;

public class PredicateDemo {

    public static void main(String[] args) {

        Predicate<Integer> p = methodVarible -> methodVarible >10;
        System.out.println(p.test(9));
        System.out.println(p.test(100));
        System.out.println(p.test(101));
    }

}
