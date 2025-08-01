package org.example.day3;

import org.example.day1.ArithmeticAbstract;

public class Demo7 {
    public static void main(String[] args) {
        ArithmeticAbstract obj2=new AddTwo();
        obj2.setData(10,20);
        obj2.compute();;
        obj2.display();
    }
}
