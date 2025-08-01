package org.example.day3;

 public class Demo1 {
    public static void main(String[] args) {
        Encapsulation obj=new Encapsulation();
        // a is not visible -> private
//        System.out.println(obj.a);//compilation err


        //same package=> accessible
        System.out.println(obj.b);
        System.out.println(obj.c);
        System.out.println(obj.d);

        //Methods
//        obj.f1(); // compilation err
        //accessed within same package
        obj.f2();
        obj.f3();
        obj.f4();


    }
}
