package org.example.day5;

import java.net.InetSocketAddress;
import java.util.*;
public class Demo2 {
    public static void main(String[] args) {
        //one way of initializing array
        Integer a[]={10,20,30,50,35};
        //second way
        Integer b[]=new Integer[]{10,20,70,120,48,160};

        List<Integer> l1=new ArrayList<>(Arrays.asList(a)); //coverts arrays to a list
        List<Integer> l2=new ArrayList<>(Arrays.asList(b));

        System.out.println(l1);
        System.out.println(l2);

        //for each loop is much easier than using iterator
        //iterator is forward moving direction
        //once it moves forward ,it cannot come back,
        //if no value found, it gives runtime err
        Iterator<Integer> it=l1.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
//            System.out.println(it.next());
        }

        // All is used when related to another collection
//        l1.addAll(2,l2);
        l1.removeAll(l2); // remove common elements in l2 and l1
        l1.removeAll(l2); //retain common elements in l2 and l1
//        System.out.println(l1);

        // convert arraylist to array




    }
}
