package org.example.day3a;

import org.example.day3.Encapsulation;
// if class has to be used in diff package, it has to be
// to use method from different class , but in same package-> extend the parent class
public class Demo1 extends Encapsulation {
    public static void main(String[] args) {
        Encapsulation obj=new Encapsulation();
        // a is not visible -> private
//        System.out.println(obj.a);//compilation err

        //same package=> accessible
//        System.out.println(obj.b);    // default
//        System.out.println(obj.c);      //protected
        System.out.println(obj.d);

        //Methods
//        obj.f1(); // compilation err
        //accessed within same package
//        obj.f2();     // default-> cannot be accessed
//       obj.f3();   //since object created,then accessed, f3 becomes "has a" relation// calling thro reference -> "has -a"relation
        obj.f4();
      //  f3(); // cannot be called as main function is static, but f3 is instance methods, works if f3 is static
//        void test1(){    // here it will give "; error" cuz function within fuction
//            f1();
//            f2();
//            f3();
//            f4();
//
//        }
    }
    void test1(){
//        f1(); //private
//        f2(); //default
        f3();
        f4();
    }
}
