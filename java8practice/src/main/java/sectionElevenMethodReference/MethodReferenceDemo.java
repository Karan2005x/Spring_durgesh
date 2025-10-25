package sectionElevenMethodReference;

public class MethodReferenceDemo {
    public static void m2(){
        System.out.println("Method Reference");
    }

    public static void main(String [] args){
        Interf i = MethodReferenceDemo ::m2;
        i.m1();
    }
}
