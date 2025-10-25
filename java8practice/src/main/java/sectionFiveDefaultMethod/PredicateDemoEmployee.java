package sectionFiveDefaultMethod;

import java.util.Objects;

public class PredicateDemoEmployee {
    String name;
    String designation;
    Double salary;
    String city;

    public PredicateDemoEmployee(String name, String designation, double salary, String city) {
        this.name = name;
        this.designation = designation;
        this.salary = salary;
        this.city = city;
    }

    @Override
    public String toString() {
        return "PredicateDemoEmployee{" +
                "name='" + name + '\'' +
                ", designation='" + designation + '\'' +
                ", salary=" + salary +
                ", city='" + city + '\'' +
                '}';
    }


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PredicateDemoEmployee)) return false;
        PredicateDemoEmployee that = (PredicateDemoEmployee) o;
        return Objects.equals(name, that.name) && Objects.equals(designation, that.designation) && Objects.equals(salary, that.salary) && Objects.equals(city, that.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, designation, salary, city);
    }
}
