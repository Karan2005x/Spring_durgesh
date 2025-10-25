package test.sectionTwo;

public class DemoThreeLambda {
    public static void main(String[] args) {
        InterfDemoThree interfdem3 = S->S.length();
        System.out.println(interfdem3.getLength("Hello World"));
        System.out.println(interfdem3.getLength("This is with Lambda Expression"));
    }
}
