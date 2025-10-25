package test.sectionTwo;

public class DemoThreadFiveLambda {

    public static void main(String[] args) {
        Runnable r = ()->{
            for (int i=0;i<10;i++)
            {
                System.out.println("Child Thread Running " + i);
            }
           };
        Thread t = new Thread(r);
        t.start();

        for (int i=0;i<10;i++)
        {
            System.out.println("Main Thread Running " + i);
        }
    }
}
