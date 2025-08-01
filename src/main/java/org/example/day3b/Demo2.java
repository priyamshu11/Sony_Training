package org.example.day3b;

public class Demo2 {
    public static void main(String[] args) {
        //type 1:Syntax for lambda expression; () -> ()
        CalculateI obj1=( a,  b)->(a%b);
        System.out.println(obj1.cal(5,2));

        //type2:Syntax  ()->{return;};

        obj1=(a,b)->{
            return a/b;
        };
        System.out.println(obj1.cal(10,5));
        f1((a,b)->(a-b));
        f1((a,b)->(a+b));
    }
    public static void f1(CalculateI obj){
        System.out.println(obj.cal(10,20));
    }
}



