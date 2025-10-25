package sectionFiveDefaultMethod;

import java.util.ArrayList;
import java.util.function.Predicate;

public class PredicateToRemoveEmpStr {
    public static void main(String[] args) {
        String [] name = {"Durga","",null,"Ravi","","Shiva",null};
        Predicate<String> prestr1 = s -> s!=null && s.length()!=0;
        ArrayList<String> list = new ArrayList<String>();

        for (String s:name){
            if(prestr1.test(s)){
                list.add(s);
            }
        }
        System.out.println("The list of valid names:");
        System.out.println(list);
    }
}
