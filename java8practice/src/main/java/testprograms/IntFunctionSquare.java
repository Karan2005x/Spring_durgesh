package testprograms;

import java.util.function.IntFunction;

public class IntFunctionSquare {
    public static void main(String[] args) {
        IntFunction<Integer> f = i -> i*i;
        System.out.println(f.apply(4));
    }
}
