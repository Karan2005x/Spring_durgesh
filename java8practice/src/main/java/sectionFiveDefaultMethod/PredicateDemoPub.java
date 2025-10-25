package sectionFiveDefaultMethod;

import java.util.function.Predicate;

public class PredicateDemoPub {
    public static void main(String[] args) {
        SoftwareEngineer [] list = {new SoftwareEngineer("Ravi",20,true),
            new SoftwareEngineer("Ram",25,true),
            new SoftwareEngineer("Shyam",30,false),
            new SoftwareEngineer("Anil",40,true),
            new SoftwareEngineer("Raghav",32,false),
            new SoftwareEngineer("Raju",24,false)};
        Predicate<SoftwareEngineer> allowed = se->se.age>=18&&se.isHavingGF==true;
        System.out.println("The allowed members into the pub are : ");
        for(SoftwareEngineer se:list){
            if (allowed.test(se)){
                System.out.println(se);
            }
        }


    }
}
class SoftwareEngineer{
    String name;
    int age;
    boolean isHavingGF;

    public SoftwareEngineer(String name, int age, boolean isHavingGF) {
        this.name = name;
        this.age = age;
        this.isHavingGF = isHavingGF;
    }

    @Override
    public String toString() {
        return "SoftwareEngineer{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", isHavingGF=" + isHavingGF +
                '}';
    }
}