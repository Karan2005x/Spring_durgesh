package sectionThree;

import java.util.TreeMap;

public class TreeMapDefaultSorting {
    public static void main(String[] args) {

        TreeMap<Integer,String> treeMap = new TreeMap<Integer,String>(((l1,l2)-> l2.compareTo(l1)));

        //TreeMap<Integer,String> treeMap = new TreeMap<Integer,String>(((l1,l2)-> (l1>l2)?-1:(l1<l2)?1:0));
        treeMap.put(100,"Durga");
        treeMap.put(300,"Durga");
        treeMap.put(600,"Durga");
        treeMap.put(700,"Durga");
        treeMap.put(899,"Durga");
        treeMap.put(900,"Durga");
        treeMap.put(567,"Durga");
        treeMap.put(567,"Durga");

        System.out.println(treeMap);

    }
}
