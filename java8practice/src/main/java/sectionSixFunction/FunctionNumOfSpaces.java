package sectionSixFunction;

import java.util.function.Function;

public class FunctionNumOfSpaces {
    public static void main(String[] args) {
        String s = "Hi!!! My name is Karan";
        Function<String,Integer> f1 = s1 -> s1.length() - s1.replaceAll(" ","").length();
        System.out.println(f1.apply(s));
    }
}
