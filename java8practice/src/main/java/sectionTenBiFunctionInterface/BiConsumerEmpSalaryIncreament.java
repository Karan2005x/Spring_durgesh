package sectionTenBiFunctionInterface;

import java.util.ArrayList;
import java.util.function.BiConsumer;

public class BiConsumerEmpSalaryIncreament {
    public static void main(String[] args) {
        ArrayList<Employees> l = new ArrayList<Employees>();
        populate(l);

        BiConsumer<Employees,Double> con = (e,d) -> {
            e.salary = e.salary+d;
        };


        for(Employees e : l){
            System.out.println("Employee Name : " + e.name);
            System.out.println("Employee Salary : " + e.salary);
            System.out.println();
        }
        System.out.println("Employees Salary After Increament : ");
        System.out.println();

        for (Employees e:l){
            con.accept(e,5000.0);
            System.out.println("New Name : " + e.name);
            System.out.println("New Salary : " + e.salary);
            System.out.println();
        }

    }

    public static void populate(ArrayList<Employees> l ){
        l.add(new Employees("Durga",20000.0));
        l.add(new Employees("Sunny",10000.0));
        l.add(new Employees("Bunny",5000.0));
        l.add(new Employees("Chinni",30000.0));
    }
}
class Employees {
    String name;
    double salary;

    public Employees(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

