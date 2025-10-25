package sectionFiveDefaultMethod;

import java.util.function.Predicate;

public class PredicateJoiningDemo {
    public static void main(String[] args) {
        int []x={10,12,15,17,18,2,20,84,87,23};
        Predicate <Integer> preint1 = i-> i>10;
        Predicate <Integer> preint2 = i-> i%2==0;
        Predicate <Integer> preint3 = i-> i>83;
        System.out.println("The numbers greater then 10 are:");
        m1(preint1,x);
        System.out.println("The even numbers are:");
        m1(preint2,x);
        System.out.println("The numbers are not greater then 10 are:");
        m1(preint1.negate(),x);
        System.out.println("The number greater then 10 and even number are:");
        m1(preint1.and(preint2),x);
        System.out.println("The number greater then 10 or even number are:");
        m1(preint1.or(preint2),x);

        System.out.println("The number greater then 10 or even number are:");
        m1(preint1.or(preint2),x);

        System.out.println("The number greater then 10 or even number are: greater then 83");
        m1(preint1.or(preint2).and(preint3),x);

    }

    public static void m1(Predicate<Integer> p, int [] x ){
        for (int x1:x){
            if(p.test(x1)){
                System.out.println(x1);
            }
        }
    }

}
