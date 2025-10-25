package sectionEightConsumer;

import java.util.function.Supplier;

public class SupplierOtp {

    public static void main(String[] args) {
        Supplier<String> suppReff = ()-> {
            String [] s1 =  {"Sunny","Bunny","Chinny","Pinny","Karan",};
            int x = (int)(Math.random()*4);
           return s1[x];
        };

        System.out.println(suppReff.get());
    }
}
