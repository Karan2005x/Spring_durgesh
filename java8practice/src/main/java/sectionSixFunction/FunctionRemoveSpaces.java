package sectionSixFunction;

import java.util.function.Function;

public class FunctionRemoveSpaces {
    public static void main(String[] args) {
        String s = "durga software solution hyderabad";
        Function <String,String> f1 = s1 -> s1.replaceAll(" ","");
        System.out.println(f1.apply(s));
    }
}
