package test.sectionTwo;

public class DemoTwoLambda {
    public static void main(String[] args) {


        InterfDemoTwo inter = (a, b) -> System.out.println(a + b);

        inter.add(10, 20);
        inter.add(50, 60);

        }
    }