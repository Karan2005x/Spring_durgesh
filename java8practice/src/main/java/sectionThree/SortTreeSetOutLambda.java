package sectionThree;

import java.util.Collections;
import java.util.TreeSet;

public class SortTreeSetOutLambda {
    public static void main(String[] args) {

        TreeSet<Integer> treeSet = new TreeSet<Integer>((obj1,  obj2) -> {

            if(obj1>obj2)
            {
                return -1;
            }
            else if ((obj1<obj2)) {
                return 1;
            } else {
                return 0;
            }
        });

        treeSet.add(0);
        treeSet.add(1);
        treeSet.add(1);
        treeSet.add(4);
        treeSet.add(7);
        treeSet.add(90);
        treeSet.add(99);
        treeSet.add(100);
        treeSet.add(80);

        System.out.println(treeSet);


    }
}
