package test.sectionTwo;

public class DemoFourLambda {
    public static void main(String[] args) {

        InterfDemoFour refver =(num) ->num*num;

        System.out.println(refver.squareInt(15));
    }
}
