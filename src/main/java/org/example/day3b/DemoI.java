package org.example.day3b;

public class DemoI {
    public static void main(String[] args) {
        //Interface Seggreation of SOLID
        //
        //ArithmeticI -> interface ,  ArithmeticTwo->Abstract Class , AddZero -> Normal Class for Specific Implemetation
        //Below reference is created of Interface, because its good practice
        //it could extend ArithmeticTwo
        ArithmeticI obj1=new AddZero();
        obj1.setData(10,30);
        obj1.compute();
        obj1.display();
    }
}
