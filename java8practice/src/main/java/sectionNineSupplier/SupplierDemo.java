package sectionNineSupplier;

import java.util.function.Supplier;

public class SupplierDemo {
    public static void main(String[] args) {
        Supplier<String> s = ()->{
            String [] s1 = {"Sunny","Hunny","Bunny","Chunni","Munni"};
            int x = (int)(Math.random()*4);
            return s1[x];
        };

        System.out.println(s.get());
        System.out.println(s.get());
        System.out.println(s.get());
        System.out.println(s.get());
    }
}
