package sectionFiveDefaultMethod;

import java.util.function.Predicate;

public class PredicateDemoNamewithK {
    public static void main(String[] args) {
        String [] name = {"Sunny","Kajal","Malika","Katrina","Kareena"};
        Predicate <String> startWithK = s -> s.charAt(0)=='K';
        System.out.println("The name starts with k are : ");
        for (String s:name){
            if (startWithK.test(s)){
                System.out.println(s);
            }
        }
    }

}
