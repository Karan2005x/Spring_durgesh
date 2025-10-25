package sectionFiveDefaultMethod;

public class StaticMethodDemo implements StaticMethodInterf{
    public static void main(String[] args) {
    StaticMethodInterf.m1();
    }

    @Override
    public void m3() {
        StaticMethodInterf.super.m3();
    }

    @Override
    public void m4() {
        StaticMethodInterf.super.m4();
    }

    @Override
    public void m5() {

    }
}
