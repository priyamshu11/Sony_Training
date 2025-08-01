package org.example.day3;

public class Encapsulation {
    private int a = 10;
    int b=20;
    protected int c=30;
    public int d=45;

//    Encapsulation(){   // has to be public or else not accessed in different package
//
//    }

    private void f1(){
        System.out.println("in F1 :"+a);
    }
    void f2(){
        System.out.println("in F2 :"+b);
    }
    protected void f3(){
        System.out.println("in F3 :"+c);
    }
    public void f4(){
        System.out.println("in F4 :"+d);
    }

}
