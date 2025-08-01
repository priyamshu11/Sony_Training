package org.example.day4;
import java.util.*;
public class Demo6 {
    public static void main(String[] args) {
//        ArrayList<Integer> ob=new ArrayList<>();//tightly coupled (can b used only for arrayList)
        List<Integer> ob=new ArrayList<>();//loosely coupled
        ob.add(10);
        ob.add(20);
        ob.add(30);
        ob.add(40);
        ob.add(50);
        ob.add(60);
        ob.add(70);
        System.out.println(ob);
        System.out.println("using For loop");
        for(int x:ob){
            System.out.print(x+" ");
        }
        System.out.println();
        System.out.println("Using Index");
        for(int i=0;i<ob.size();i++){
            System.out.print(ob.get(i)+" ");
        }
        System.out.println();
        System.out.println("\nusing method refrence;");
        ob.forEach(System.out::print);

        System.out.println("\n using static method reference");
        ob.forEach(Demo6::f1 );

        Demo6 obj2=new Demo6();
        System.out.println("\n using instanc method reference");
        ob.forEach(obj2::f2);

        System.out.println("Using lambda expression for a method");
    }

    public static void f1(Integer x){
        Integer y=x*x;
        System.out.print(x+"--> "+ y );
    }

    public void f2(Integer x){
        Double y=Math.sqrt(x);
        System.out.println(x+"--> "+y);
    }
}
