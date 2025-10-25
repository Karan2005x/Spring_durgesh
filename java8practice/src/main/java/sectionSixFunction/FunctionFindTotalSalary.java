package sectionSixFunction;

import java.util.ArrayList;

import java.util.function.Function;

import static sectionSixFunction.Employee.populate;

public class FunctionFindTotalSalary {
    public static void main(String[] args) {
        ArrayList<Employee> l = new ArrayList<Employee>();
        populate(l);

        Function<ArrayList<Employee>,Double> f1 = emp ->{
            Double total = 0.0;
            for(Employee e:l){
                total = total+e.salary;
            }
            return total;

        };
        System.out.println(l);
        System.out.println("Total Salary : "+ f1.apply(l));
    }
}

/*public class Employee {
    String name;
    Double salary;

    public Employee(String name, Double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }

    public static void populate(ArrayList<Employee> l){
        l.add(new Employee("Sunny", 10000.0));
        l.add(new Employee("Bunny", 20000.0));
        l.add(new Employee("Hunny", 30000.0));
        l.add(new Employee("Chunni", 45000.0));
        l.add(new Employee("Pinni", 55000.0));
    }

}

}*/

