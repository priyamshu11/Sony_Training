package org.example.day3;

public class Demo6 {
    public static void main(String[] args) {
        Add1 obj1=new Add1();
        //"Has a" relation
        obj1.obj2.setData(30,40);
        obj1.compute();
        obj1.obj2.display();
    }
}
