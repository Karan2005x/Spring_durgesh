package test.sectionTwo;

public class DemoTwoTest {
    public static void main(String arg[])
    {
         DemoTwo demo2 = new DemoTwo();

         InterfDemoTwo demo2Interf = new DemoTwo();

        demo2Interf.add(10,20);

        demo2.add(50,40);
    }
}
