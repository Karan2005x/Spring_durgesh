package test.sectionTwo;

public class DemoThreadFive {

    public static void main(String[] args) {

        Runnable r = new DemoFive();
        Thread t = new Thread(r);
        t.start();

        for(int i=0 ; i<10; i++){
            System.out.println("Main Thread " + i);
        }
    }
}
