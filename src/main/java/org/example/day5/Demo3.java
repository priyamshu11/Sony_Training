package org.example.day5;

import java.util.*;

public class Demo3 {
    public static void main(String[] args) {
        Set<String> set1=new HashSet<>();

        set1.add("nibb");
        set1.add("niba");
        set1.add("nibc");
        set1.add("nibd");
        System.out.println(set1);

        Queue<Integer> q1=new LinkedList<>();
        q1.add(10);
        q1.add(20);
        System.out.println(q1);
        System.out.println(q1.remove());
        System.out.println(q1);
        System.out.println(q1.remove());
    }

}
