package testprograms;

import java.util.function.IntPredicate;

public class IntPredicateDemo {
    public static void main(String[] args) {
        IntPredicate p = (s) -> s<=5;
        System.out.println(p.test(4));
    }
}
