package org.example.day2;

public class Demo1 {
    public static void main(String[] args) {
        PractiseConstructor ob1=new PractiseConstructor(3);
        ob1.f1();
        System.out.println("---------");
        PractiseConstructor obj2;//declaration
        obj2=new PractiseConstructor();    //definiton.in output -> static block and f1 block cannot be found.

    }
}
