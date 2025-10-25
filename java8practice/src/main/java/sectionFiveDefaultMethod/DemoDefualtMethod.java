package sectionFiveDefaultMethod;

public class DemoDefualtMethod implements  DefaultMethodInterfOne, DefaultMethodInterfTwo
{
    public static void main(String[] args) {

        DemoDefualtMethod obj = new DemoDefualtMethod();
        obj.m1();
    }


    @Override
    public void m1() {
        DefaultMethodInterfTwo.super.m1();
    }
}
