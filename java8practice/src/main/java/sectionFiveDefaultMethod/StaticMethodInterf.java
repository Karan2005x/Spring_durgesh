package sectionFiveDefaultMethod;

@FunctionalInterface
public interface StaticMethodInterf {
    public static void m1() {
        System.out.println("Interface Static Method M1");
    }

    public static void m2() {
        System.out.println("Interface Static Method M2");
    }

    default void m3() {
        System.out.println("Interface Default Method M2");
    }

    default void m4() {
        System.out.println("Interface Default Method M4");
    }

    abstract public void m5();



}
