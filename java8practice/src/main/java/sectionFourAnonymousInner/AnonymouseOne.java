package sectionFourAnonymousInner;

public class AnonymouseOne {
        int x = 888;

    public void m2() {
        Intef i = new Intef() {
            int x = 999;

            public void m1() {
                System.out.println(x);
                }
            };
            i.m1();
        }

}

