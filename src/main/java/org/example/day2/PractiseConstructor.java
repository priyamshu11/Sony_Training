package org.example.day2;

class P1{
    public P1(){
        System.out.println("i am in zero P1");
    }
    public P1(int x){
        System.out.println("P1 one arg"+x);
    }
    static{
        System.out.println("static super");
    }
    {
        System.out.println("super anony");
    }
}
public class PractiseConstructor extends P1 {
    {
        System.out.println("i am anonymous constructor" );
    }
    public PractiseConstructor(int a){
//        this();//calling the default constructor
//        super(a);
        System.out.println("i am one arg constructor");
//        this();//calling the default constructor. Placing this below will give error,
    }

   public PractiseConstructor(){
        super();//call the super class constructor. no differene in output
       System.out.println("I am zero arg construtor");
    }
    public void f1(){
        System.out.println("i am in f1");
    }
    static{
        System.out.println("i am bottom anonymous constructor" );
    }
}
