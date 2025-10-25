package sectionFiveDefaultMethod;

import java.util.function.Predicate;

public class PredicateDemoSecond {

public static void main(String [] args){

    Predicate<String> predicateval = str -> str.length()>5;
    System.out.println(predicateval.test("Hello World"));
    System.out.println(predicateval.test("Hell"));

    System.out.println(PredicateDemoSecond.lengthofStr("Samsung"));

}
    public static boolean lengthofStr(String s){
        if(s.length()>5){
            return true;}
        else {
            return false;}
    }
}
