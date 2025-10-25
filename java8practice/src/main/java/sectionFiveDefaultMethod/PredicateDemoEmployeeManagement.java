package sectionFiveDefaultMethod;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;


public class PredicateDemoEmployeeManagement {
    public static void main(String[] args) {
        List<PredicateDemoEmployee> list = new ArrayList<PredicateDemoEmployee>();
        list.add(new PredicateDemoEmployee("John Deo","Engineer",61000,"Jaipur"));
        list.add(new PredicateDemoEmployee("Martin Deo","Designer",75000,"Kota"));
        list.add(new PredicateDemoEmployee("Sohn Deo","Manager",100000,"MP"));
        list.add(new PredicateDemoEmployee("N.K.","Engineer",20000,"Banglore"));
        list.add(new PredicateDemoEmployee("Omy","Manager",125000,"Ajmer"));
        list.add(new PredicateDemoEmployee("Kalpesh","Designer",10000,"Nagaur"));
        list.add(new PredicateDemoEmployee("Durga","CEO",30000,"Hyderabad"));

        System.out.println("Engineer Information : ");
        Predicate <PredicateDemoEmployee> pre1 = preemp -> preemp.designation.equals("Engineer");
        display(pre1,list);

        System.out.println("Employee salary less than 50000 : ");
        Predicate<PredicateDemoEmployee> pre2 = preemp->preemp.salary<50000.00;
        display(pre2,list);

        System.out.println("Banglore Employee Info : ");
        Predicate<PredicateDemoEmployee> pre3 = preemp->preemp.city.equals("Banglore");
        display(pre3,list);

        System.out.println("Engineer and salary less then 90000 eligible for hike : ");
        display(pre2.and(pre1),list);

        System.out.println("All employees who are not engineers  : ");
        display(pre1.negate(),list);

        System.out.println("All employees who are engineers or from Banglore");
        display(pre1.or(pre3),list);

        System.out.println("Check is employee CEO : ");


      Predicate<PredicateDemoEmployee> isCEO = Predicate.isEqual(new PredicateDemoEmployee("Durga","CEO",30000,"Hyderabad"));



        PredicateDemoEmployee e1 = new PredicateDemoEmployee("Durga","CEO",30000,"Hyderabad");
        PredicateDemoEmployee e2 = new PredicateDemoEmployee("Sunny","Manager",20000,"Hyderabad");

        System.out.println(isCEO.test(e1));
        System.out.println(isCEO.test(e2));
    }

    public static void display(Predicate<PredicateDemoEmployee> p, List <PredicateDemoEmployee> list) {
        for(PredicateDemoEmployee emp:list){
            if(p.test(emp)){
                System.out.println(emp);
            }
        }
    }
}
